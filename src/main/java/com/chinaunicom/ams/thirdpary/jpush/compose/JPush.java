package com.chinaunicom.ams.thirdpary.jpush.compose;

import cn.jiguang.common.resp.APIConnectionException;
import cn.jiguang.common.resp.APIRequestException;
import cn.jpush.api.JPushClient;
import cn.jpush.api.push.PushResult;
import cn.jpush.api.push.model.Options;
import cn.jpush.api.push.model.Platform;
import cn.jpush.api.push.model.PushPayload;
import cn.jpush.api.push.model.audience.Audience;
import cn.jpush.api.push.model.notification.Notification;
import com.chinaunicom.ams.common.component.IdWorker;
import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.common.springconfig.AmsPushConfig;
import com.chinaunicom.ams.common.util.JsonUtil;
import com.chinaunicom.ams.thirdpary.umeng.dto.PushResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.Map;

/**
 * @description: 极光推送
 * @date: 2021-06-06 15:26
 * @author: Caozhitong
 * @copyright: 2021, All Rights Reserved.
 */
@Slf4j
@Component
public class JPush {

    @Value("${spring.profiles.active}")
    private String active;
    @Resource
    private IdWorker idWorker;
    @Resource
    private AmsPushConfig amsPushConfig;

    private JPushClient jPushClient;

    @PostConstruct
    public void init() {
        jPushClient = new JPushClient(amsPushConfig.getJpushMasterSecret(), amsPushConfig.getJpushAppKey());
    }

    /**
     * 安卓推送通知
     *
     * @param deviceId 设备Device Token
     * @param title    标题
     * @param message  推送消息
     * @param extras   扩展参数
     * @return
     */
    public ComResult<PushResult> sendAndroidAlert(String deviceId, String title, String message, Map<String, String> extras) {
        PushPayload pushPayload = PushPayload.newBuilder()
                .setPlatform(Platform.android())
                .setAudience(Audience.registrationId(deviceId))
//                .setCid(String.valueOf(idWorker.nextId()))
                .setNotification(Notification.android(message, title, extras))
                .build();

        return commonPush(pushPayload);
    }

    /**
     * Ios推送通知
     *
     * @param deviceId 设备Device Token
     * @param message  推送消息
     * @param extras   扩展参数
     * @return
     */
    public ComResult<PushResult> sendIosAlert(String deviceId, String message, Map<String, String> extras) {
        PushPayload pushPayload = PushPayload.newBuilder()
                .setPlatform(Platform.ios())
                .setAudience(Audience.registrationId(deviceId))
//                .setCid(String.valueOf(idWorker.nextId()))
                .setNotification(Notification.ios(message, extras))
                .build();

        return commonPush(pushPayload);
    }


    private ComResult<PushResult> commonPush(PushPayload pushPayload) {
        ComResult<PushResult> result = ComResult.success();
        if (active.equals("prd")) {
            pushPayload.resetOptionsApnsProduction(true);
        } else {
            pushPayload.resetOptionsApnsProduction(false);
        }

        try {
            log.info("推送请求结果{}", pushPayload.toString());
            PushResult pushResult = jPushClient.sendPush(pushPayload);
            log.info("推送应答结果{}", pushResult.toString());
            result.setData(pushResult);
        } catch (Exception e) {
            result.setSuccess(false);
            log.error("极光推送异常:", e);
        }
        return result;
    }
}
