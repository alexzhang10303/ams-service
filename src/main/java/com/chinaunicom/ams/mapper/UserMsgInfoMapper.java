package com.chinaunicom.ams.mapper;

import com.chinaunicom.ams.common.page.IPageInfo;
import com.chinaunicom.ams.entity.UserMsgInfo;
import com.chinaunicom.ams.model.UserMsgModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;
import java.util.Set;

@Repository
public interface UserMsgInfoMapper extends BaseMapper<UserMsgInfo> {
    /**
     * 查询推送信息
     *
     * @param user
     * @return
     */
    IPageInfo<UserMsgModel> selectByCondition(@Param("user")UserMsgInfo user);

    /**
     * 查询待确认信息数量
     *
     * @param userId
     * @param type
     * @return
     */
    Long selectUnConfirmCount(@Param("userId")Long userId,@Param("type")Long type);

    /**
     * 查询待确认信息batchNO
     *
     * @param type
     * @param userId
     * @return
     */
    String selectUnConfirmBatchNoByType(@Param("type")Long type,@Param("userId")Long userId);

    /**
     * 查询已存在的通知人清单
     *
     * @param leaveRecordId
     * @param type
     * @return
     */
    Set<Long> selectNoticeUserListByLeaveId(@Param("leaveRecordId")String leaveRecordId, @Param("type")Long type);

    /**
     * 查询请假关联的通知人信息
     *
     * @param leaveRecordId
     * @return
     */
    List<UserMsgInfo> selectByLeaveRecordId(@Param("leaveRecordId")Long leaveRecordId);

    /**
     * 批量插入通知信息
     *
     * @param list
     * @return
     */
    int insertBatch(@Param("list")List<UserMsgInfo> list);

    /**
     * 更新待确认信息
     *
     * @param userId
     * @param list
     * @param status
     * @return
     */
    int updateConfirmStatus(@Param("userId")Long userId,@Param("list")List<String> list,@Param("status")Long status);

    /**
     * 更新随机考勤待确认信息
     *
     * @param userId
     * @param randomId
     * @param status
     * @return
     */
    int updateRandomStatus(@Param("userId")Long userId,@Param("randomId")String randomId,@Param("status")Long status);

    /**
     * 查询未发送信息
     *
     * @param
     * @return
     */
    List<UserMsgModel> selectUnSendMsg();

    /**
     * 查询未处理信息
     *
     * @param
     * @return
     */
    List<UserMsgModel> selectUnProcessMsg();

    /**
     * 查询默认通知人员
     *
     * @param
     * @return
     */
    List<UserMsgInfo> selectDefaultUserToNotice(@Param("groupId")Long groupId,@Param("level")String level);
}