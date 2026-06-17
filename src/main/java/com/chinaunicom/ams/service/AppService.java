package com.chinaunicom.ams.service;

import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.*;
import com.chinaunicom.ams.entity.ChangeRecordInfo;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;

import java.io.IOException;

public interface AppService {

    /**
     * 根据JwtToken获取当前登陆用户
     *
     * @return
     */
    ComResult currentUser();

    /**
     * 获取当前系统设置
     *
     * @return
     */
    ComResult currentSetting();

    /**
     * 登录
     *
     * @param userDto
     * @return
     */
    ComResult login(UserDto userDto);

    /**
     * 更新推送ID
     *
     * @param userDto
     * @return
     */
    ComResult updateMsgId(UserDto userDto);

    /**
     * 找回密码
     *
     * @param userDto
     * @return
     */
    ComResult resetPwd(UserDto userDto);

    /**
     * 修改密码
     *
     * @param userDto
     * @return
     */
    ComResult editPwd(UserDto userDto);

    /**
     * 发送验证码
     *
     * @param userDto
     * @return
     */
    ComResult sendCAPTCHA(UserDto userDto);

    /**
     * 版本校验
     *
     * @param versionDto
     * @return
     */
    ComResult version(VersionDto versionDto);

    /**
     * 考勤打卡
     *
     * @param attendanceInfoDto
     * @return
     */
    ComResult chockIn(AttendanceRecordInfoDto attendanceInfoDto) throws IOException;

    /**
     * 查询排班信息（按年月）
     *
     * @param attendanceInfoDto
     * @return
     */
    ComResult queryShiftInfo(AttendanceRecordInfoDto attendanceInfoDto);

    /**
     * 查询考勤信息（按年月）
     *
     * @param attendanceInfoDto
     * @return
     */
    ComResult queryAttendanceInfo(AttendanceRecordInfoDto attendanceInfoDto);

    /**
     * 排班信息确认（按年月）
     *
     * @param attendanceInfoDto
     * @return
     */
    ComResult confirmShiftInfo(AttendanceRecordInfoDto attendanceInfoDto);

    /**
     * 考勤信息确认（按年月）
     *
     * @param attendanceInfoDto
     * @return
     */
    ComResult confirmAttendanceInfo(AttendanceRecordInfoDto attendanceInfoDto);

    /**
     * 查询个人年假信息
     *
     * @param annualLeaveInfoDto
     * @return
     */
    ComResult queryAnnualLeave(AnnualLeaveInfoDto annualLeaveInfoDto);

    /**
     * 查询人员名单（按组织id）
     *
     * @param groupInfoDto
     * @return
     */
    ComResult queryUserInfoByGroupId(GroupInfoDto groupInfoDto);

    /**
     * 查询下级组织信息（按组织id）
     *
     * @param groupInfoDto
     * @return
     */
    ComResult querySubGroupByGroupId(GroupInfoDto groupInfoDto);

    /**
     * 查询人员信息（根据组织、职级、姓名关键字）
     *
     * @param userDto
     * @return
     */
    ComResult queryUserInfo(UserDto userDto);

    /**
     * 查询推送信息（按组织id）
     *
     * @param msgDto
     * @return
     */
    ComResult queryMsg(MsgDto msgDto);

    /**
     * 查询待确认信息
     *
     * @param msgDto
     * @return
     */
    ComResult queryUnConfirmInfo(MsgDto msgDto);

    /**
     * 查询个人信息
     *
     * @param userDto
     * @return
     */
    ComResult queryPersonalInfo(UserDto userDto);

    /**
     * 实时定位上传
     *
     * @param realTimeRecordInfoDto
     * @return
     */
    ComResult realtimeLocation(RealTimeRecordInfoDto realTimeRecordInfoDto);

    /**
     * 抽查打卡
     *
     * @param randomRecordInfoDto
     * @return
     */
    ComResult randomChockIn(RandomRecordInfoDto randomRecordInfoDto) throws IOException;

    /**
     * 查询请假类别
     *
     * @param
     * @return
     */
    ComResult queryLeaveType();

    /**
     * 查询抽查打卡信息
     *
     * @param randomRecordInfoDto
     * @return
     */
    ComResult queryRandomInfo(RandomRecordInfoDto randomRecordInfoDto);

    /**
     * 请假申请
     *
     * @param leaveRecordInfoDto
     * @return
     */
    ComResult addLeaveInfo(LeaveRecordInfoDto leaveRecordInfoDto);

    /**
     * 请假撤销
     *
     * @param leaveRecordInfoDto
     * @return
     */
    ComResult cancelLeaveInfo(LeaveRecordInfoDto leaveRecordInfoDto);

    /**
     * 查询替换人员信息
     *
     * @param changeRecordInfoDto
     * @return
     */
    ComResult queryReplaceUserList(ChangeRecordInfoDto changeRecordInfoDto);

    /**
     * 请假历史查询
     *
     * @param leaveRecordInfoDto
     * @return
     */
    ComResult queryLeaveHistory(LeaveRecordInfoDto leaveRecordInfoDto);

    /**
     * 请假审批记录
     *
     * @param leaveRecordInfoDto
     * @return
     */
    ComResult queryLeaveApprovalInfo(LeaveRecordInfoDto leaveRecordInfoDto);

    /**
     * 请假审批
     *
     * @param leaveRecordInfoDto
     * @return
     */
    ComResult approvalLeaveInfo(LeaveRecordInfoDto leaveRecordInfoDto);


    /**
     * 第一次面部照片采集
     * @param userDto
     * @return
     */
    ComResult uploadFaceImageFirst(UserDto userDto);

    /**
     * 班组查询
     * @param teamDto
     * @return
     */
    ComResult queryTeamInfo(TeamDto teamDto);

    /**
     * 新增排班人员
     * @param attendanceInfoDto
     * @return
     */
    ComResult addShiftInfo(AttendanceRecordInfoDto attendanceInfoDto);

    /**
     * 删除排班人员
     * @param attendanceInfoDto
     * @return
     */
    ComResult deleteShiftInfo(AttendanceRecordInfoDto attendanceInfoDto);

    /**
     * 驻点查询
     * @param
     * @return
     */
    ComResult queryCustomerList();

    /**
     * 岗位查询
     * @param stationDto
     * @return
     */
    ComResult queryStationList(StationDto stationDto);

    /**
     * 当前班组排班查询
     * @param attendanceInfoDto
     * @return
     */
    ComResult queryCurrentTeamShift(AttendanceRecordInfoDto attendanceInfoDto);

    /**
     * 查询可排班人员
     * @param attendanceInfoDto
     * @return
     */
    ComResult queryFreeUserList(AttendanceRecordInfoDto attendanceInfoDto);

    /**
     * 查询未下发排班信息
     * @param
     * @return
     */
    ComResult queryUnSendShiftInfo(AttendanceRecordInfoDto attendanceInfoDto);

    /**
     * 查询未下发排班信息
     * @param attendanceInfoDto
     * @return
     */
    ComResult sendShiftInfo(AttendanceRecordInfoDto attendanceInfoDto);

}
