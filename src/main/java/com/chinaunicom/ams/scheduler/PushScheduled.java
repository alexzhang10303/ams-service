package com.chinaunicom.ams.scheduler;

import com.chinaunicom.ams.common.constant.Constants;
import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.entity.UserMsgInfo;
import com.chinaunicom.ams.mapper.AttendanceRecordInfoMapper;
import com.chinaunicom.ams.mapper.UserMsgInfoMapper;
import com.chinaunicom.ams.model.UserMsgModel;
import com.chinaunicom.ams.thirdpary.jpush.compose.JPush;
import com.chinaunicom.ams.thirdpary.umeng.compose.UmengPush;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * @description: 推送定时器
 * @date: 2021-05-27 14:43
 * @author: Caozhitong
 * @copyright: 2021, All Rights Reserved.
 */
@Component
@Slf4j
public class PushScheduled {

    @Autowired
    private UserMsgInfoMapper userMsgInfoMapper;


    @Autowired
    private JPush jPush;

    /**
     * 持有锁的最短时间：5分钟
     */
    private static final String lockAtLeast = "PT5M";

    /**
     * 持有锁的最长时间：30分钟
     */
    private static final String lockAtMost = "PT30M";

    @Scheduled(cron = "0 0/5 * * * ? ")
    @SchedulerLock(name = "appPush", lockAtLeastFor = lockAtLeast, lockAtMostFor = lockAtMost)
    public void appPush() {


        //查询未发送消息清单
        for (UserMsgModel model : userMsgInfoMapper.selectUnProcessMsg()) {

            //更新消息状态
            model.setStatus(Constants.MsgStatus.SEND.code);

            if (userMsgInfoMapper.updateByPrimaryKey(model) != 1) {
                log.error("消息发送状态更新异常: id = {}", model.getId().toString());
            }

        }

        //逐批次发送信息
        for (UserMsgModel unSendModel : userMsgInfoMapper.selectUnSendMsg()) {
            if (unSendModel.getMsgId() == null) {
                log.error("无效对象的消息推送: id = {}", unSendModel.getId().toString());
            } else {

                ComResult result = null;

                //iOS
                if (Constants.OsType.IOS.code.equals(unSendModel.getOsType())) {
                    result = jPush.sendIosAlert(unSendModel.getMsgId(), unSendModel.getText(), null);
                }
                //android
                else if (Constants.OsType.ANDROID.code.equals(unSendModel.getOsType())) {
                    result = jPush.sendAndroidAlert(unSendModel.getMsgId(), unSendModel.getTitle(), unSendModel.getText(), null);
                }
                if (result.isSuccess()){
                    unSendModel.setSendResult(Constants.MsgResult.SUCCESSED.code);
                    unSendModel.setSendDate(LocalDateTime.now());
                    if (userMsgInfoMapper.updateByPrimaryKey(unSendModel) != 1) {
                        log.error("消息发送成功更新异常: id = {}", unSendModel.getId().toString());
                    }
                }
                else {
                    unSendModel.setSendResult(Constants.MsgResult.FAILED.code);
                    unSendModel.setSendDate(LocalDateTime.now());
                    if (userMsgInfoMapper.updateByPrimaryKey(unSendModel) != 1) {
                        log.error("消息发送失败更新异常: id = {}", unSendModel.getId().toString());
                    }
                }
            }
        }
    }
}
