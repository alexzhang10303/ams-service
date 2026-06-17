package com.chinaunicom.ams.controller;


import com.chinaunicom.ams.common.annotation.JwtIgnore;
import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.*;
import com.chinaunicom.ams.dto.valid.ValidGroup;
import com.chinaunicom.ams.service.AppService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 移动端Controller
 *
 * @author: alexzhang
 * @sice: Created by 2021-3-30 下午 10:20
 * @version: 1.0.0
 */
@RestController
@RequestMapping("/API/App")
@Api(value = "AppController", tags = "移动端Controller")
public class AppController {


    @Autowired
    private AppService appService;

    /**
     * 登录模块
     */
    @ApiOperation(value = "获取当前登陆用户")
    @PostMapping("/currentUser")
    public ComResult currentUser() throws Exception {
        return appService.currentUser();
    }

    @ApiOperation(value = "获取当前系统设置")
    @PostMapping("/currentSystemSetting")
    public ComResult currentSystemSetting() throws Exception {
        return appService.currentSetting();
    }

    @ApiOperation(value = "首次上传照片", notes = "请求参数:image（必填，base64）")
    @PostMapping("/uploadImage")
    public ComResult uploadImage(@Validated({ValidGroup.AppUploadImage.class}) @RequestBody UserDto userDto) throws Exception {
        return appService.uploadFaceImageFirst(userDto);
    }

    @ApiOperation(value = "登录", notes = "请求参数:loginNo（必填），password（必填），deviceNo(必填),mobileOS(必填，1-Android，2-iOS，3-其他)")
    @PostMapping("/login")
    @JwtIgnore
    public ComResult login(@RequestBody UserDto userDto) throws Exception {
        return appService.login(userDto);
    }

    @ApiOperation(value = "更新推送id", notes = "请求参数:id（必填，用户ID），msgId(必填)")
    @PostMapping("/updateMsgId")
    public ComResult updateMsgId(@RequestBody UserDto userDto) throws Exception {
        return appService.updateMsgId(userDto);
    }

    @ApiOperation(value = "获取验证码", notes = "请求参数:loginNo（必填）")
    @PostMapping("/getCAPTCHA")
    @JwtIgnore
    public ComResult getCAPTCHA(@RequestBody UserDto userDto) throws Exception {
        return appService.sendCAPTCHA(userDto);
    }

    @ApiOperation(value = "找回密码", notes = "请求参数:loginNo（必填），newPassword(必填)，captcha（必填）")
    @PostMapping("/resetPwd")
    @JwtIgnore
    public ComResult resetPwd(@RequestBody UserDto userDto) throws Exception {
        return appService.resetPwd(userDto);
    }

    @ApiOperation(value = "版本校验", notes = "请求参数:releaseId（必填，Long）,mobileOS(必填，1-Android，2-iOS，3-Android（无google框架），4-其他)")
    @PostMapping("/version")
    public ComResult version(@RequestBody VersionDto versionDto) throws Exception {
        return appService.version(versionDto);
    }

    /**
     * 排班模块
     */
    @ApiOperation(value = "排班信息查询（按年月）", notes = "请求参数:current（必填，-1为查询全部），pageSize（必填，-1为查询全部），startDate,endDate，teamConfirmStatus,shiftBatchNo")
    @PostMapping("/queryShiftInfo")
    public ComResult queryShiftInfo(@RequestBody AttendanceRecordInfoDto attendanceInfoDto) throws Exception {
        return appService.queryShiftInfo(attendanceInfoDto);
    }

    @ApiOperation(value = "排班信息确认（按年月）", notes = "请求参数:shiftList (必填,班组id列表，List<item=（id）>)")
    @PostMapping("/confirmShiftInfo")
    public ComResult confirmShiftInfo(@RequestBody AttendanceRecordInfoDto attendanceInfoDto) throws Exception {
        return appService.confirmShiftInfo(attendanceInfoDto);
    }

    @ApiOperation(value = "班组查询", notes = "请求参数:current（必填，-1为查询全部），pageSize（必填，-1为查询全部），customerId,stationId")
    @PostMapping("/queryTeamInfo")
    public ComResult queryTeamInfo(@RequestBody TeamDto teamDto) throws Exception {
        return appService.queryTeamInfo(teamDto);
    }

    @ApiOperation(value = "驻点查询", notes = "请求参数:")
    @PostMapping("/queryCustomerList")
    public ComResult queryCustomerList() throws Exception {
        return appService.queryCustomerList();
    }

    @ApiOperation(value = "岗位查询", notes = "请求参数:customerId")
    @PostMapping("/queryStationList")
    public ComResult queryStationList(@RequestBody StationDto stationDto) throws Exception {
        return appService.queryStationList(stationDto);
    }

    @ApiOperation(value = "当前班组排班查询", notes = "请求参数:teamId（必填），teamDateStr（必填,yyyy-MM-dd）")
    @PostMapping("/queryCurrentTeamShift")
    public ComResult queryCurrentTeamShift(@RequestBody AttendanceRecordInfoDto attendanceInfoDto) throws Exception {
        return appService.queryCurrentTeamShift(attendanceInfoDto);
    }

    @ApiOperation(value = "查询可排班人员", notes = "请求参数:current（必填，-1为查询全部），pageSize（必填，-1为查询全部）,teamId（必填），teamDateStr（必填,yyyy-MM-dd）")
    @PostMapping("/queryFreeUserList")
    public ComResult queryFreeUserList(@RequestBody AttendanceRecordInfoDto attendanceInfoDto) throws Exception {
        return appService.queryFreeUserList(attendanceInfoDto);
    }

    @ApiOperation(value = "新增排班人员", notes = "请求参数:teamId（必填），teamDateStr（必填,yyyy-MM-dd）,hours(必填),userIdList（必填,List<item =（id）>）")
    @PostMapping("/addShiftInfo")
    public ComResult addShiftInfo(@RequestBody AttendanceRecordInfoDto attendanceInfoDto) throws Exception {
        return appService.addShiftInfo(attendanceInfoDto);
    }

    @ApiOperation(value = "删除排班人员", notes = "请求参数:id（必填）")
    @PostMapping("/deleteShiftInfo")
    public ComResult deleteShiftInfo(@RequestBody AttendanceRecordInfoDto attendanceInfoDto) throws Exception {
        return appService.deleteShiftInfo(attendanceInfoDto);
    }

    @ApiOperation(value = "查询未下发排班信息", notes = "请求参数:current（必填，-1为查询全部），pageSize（必填，-1为查询全部）")
    @PostMapping("/queryUnSendShiftInfo")
    public ComResult queryUnSendShiftInfo(@RequestBody AttendanceRecordInfoDto attendanceInfoDto) throws Exception {
        return appService.queryUnSendShiftInfo(attendanceInfoDto);
    }

    @ApiOperation(value = "下发排班信息", notes = "请求参数:confirmIdList（必填,List<item =（id）>）")
    @PostMapping("/sendShiftInfo")
    public ComResult sendShiftInfo(@RequestBody AttendanceRecordInfoDto attendanceInfoDto) throws Exception {
        return appService.sendShiftInfo(attendanceInfoDto);
    }

    /**
     * 考勤模块
     */
    @ApiOperation(value = "考勤打卡", notes = "请求参数:shiftInfoId(必填，当前考勤id),currentRadius(必填，当前有效打卡半径，精确到米),image（必填，base64）,teamDateStr(必填，终端日期),（onDutyLongitude,onDutyLatitude,onDutyStatus:1-未打卡，2-已打卡，3-迟到）（offDutyLongitude,offDutyLatitude,offDutyStatus:1-未打卡，2-已打卡，3-早退）（二选一必填）")
    @PostMapping("/chockIn")
    public ComResult chockIn(@RequestBody AttendanceRecordInfoDto attendanceInfoDto) throws Exception {
        return appService.chockIn(attendanceInfoDto);
    }

    @ApiOperation(value = "考勤信息查询（按年月）", notes = "请求参数:startDate,endDate，current（必填，-1为查询全部），pageSize（必填，-1为查询全部），attendanceBatchNo")
    @PostMapping("/queryAttendanceInfo")
    public ComResult queryAttendanceInfo(@RequestBody AttendanceRecordInfoDto attendanceInfoDto) throws Exception {
        return appService.queryAttendanceInfo(attendanceInfoDto);
    }

    @ApiOperation(value = "考勤信息确认（按年月）", notes = "请求参数:attendanceList (必填,考勤id列表，List<item=（id）>)")
    @PostMapping("/confirmAttendanceInfo")
    public ComResult confirmAttendanceInfo(@RequestBody AttendanceRecordInfoDto attendanceInfoDto) throws Exception {
        return appService.confirmAttendanceInfo(attendanceInfoDto);
    }

    @ApiOperation(value = "实时上传个人定位信息", notes = "请求参数:localRecordId(必填，当前班次id),longitude（必填），latitude(必填)，deviceNo(必填),distance(必填,与当前打卡岗位的半径距离，米)")
    @PostMapping("/realtimeLocation")
    public ComResult realtimeLocation(@RequestBody RealTimeRecordInfoDto realTimeRecordInfoDto) throws Exception {
        return appService.realtimeLocation(realTimeRecordInfoDto);
    }

    @ApiOperation(value = "抽查打卡", notes = "请求参数:id(必填),longitude（必填），latitude(必填)，distance（必填，距离当前岗点的距离，米），image(必填，base64)")
    @PostMapping("/randomChockIn")
    public ComResult randomChockIn(@RequestBody RandomRecordInfoDto randomRecordInfoDto) throws Exception {
        return appService.randomChockIn(randomRecordInfoDto);
    }

    @ApiOperation(value = "查询抽查打卡信息", notes = "请求参数:localRecordId(抽查班次ID)")
    @PostMapping("/queryRandomInfo")
    public ComResult queryRandomInfo(@RequestBody RandomRecordInfoDto randomRecordInfoDto) throws Exception {
        return appService.queryRandomInfo(randomRecordInfoDto);
    }

    /**
     * 请假模块
     */
    @ApiOperation(value = "查询请假类别", notes = "请求参数:")
    @PostMapping("/leaveType")
    public ComResult leaveType() throws Exception {
        return appService.queryLeaveType();
    }

    @ApiOperation(value = "请假申请", notes = "请求参数:leaveTypeId（必填），reason（必填），startDate（必填），endDate（必填），hours（必填），noticeList(人员id列表，List<item=(userId)>)")
    @PostMapping("/addLeaveInfo")
    public ComResult addLeaveInfo(@RequestBody LeaveRecordInfoDto leaveRecordInfoDto) throws Exception {
        return appService.addLeaveInfo(leaveRecordInfoDto);
    }

    @ApiOperation(value = "请假撤销", notes = "请求参数:id(必填)")
    @PostMapping("/cancelLeaveInfo")
    public ComResult cancelLeaveInfo(@RequestBody LeaveRecordInfoDto leaveRecordInfoDto) throws Exception {
        return appService.cancelLeaveInfo(leaveRecordInfoDto);
    }

    @ApiOperation(value = "查询个人年假信息", notes = "请求参数:year（必填，YYYY）")
    @PostMapping("/queryAnnualLeave")
    public ComResult queryAnnualLeave(@RequestBody AnnualLeaveInfoDto annualLeaveInfoDto) throws Exception {
        return appService.queryAnnualLeave(annualLeaveInfoDto);
    }

    @ApiOperation(value = "查询个人请假历史", notes = "请求参数:current（必填，-1为查询全部），pageSize（必填，-1为查询全部），leaveTypeId，isEffective（不传查全部，1-未生效，2-已生效）")
    @PostMapping("/queryLeaveHistory")
    public ComResult queryLeaveHistory(@RequestBody LeaveRecordInfoDto leaveRecordInfoDto) throws Exception {
        return appService.queryLeaveHistory(leaveRecordInfoDto);
    }

    @ApiOperation(value = "请假审批信息查询", notes = "请求参数:current（必填，-1为查询全部），pageSize（必填，-1为查询全部）,approvalType(审批类型：1-未审批，2-已审批)")
    @PostMapping("/queryLeaveApprovalInfo")
    public ComResult queryLeaveApprovalInfo(@RequestBody LeaveRecordInfoDto leaveRecordInfoDto) throws Exception {
        return appService.queryLeaveApprovalInfo(leaveRecordInfoDto);
    }

    @ApiOperation(value = "请假审批", notes = "请求参数:id(必填，请假单id)，firstApprovalStatus/secondApprovalStatus（二选一必填，2-同意，3-拒绝），shiftList(排班列表，List<item=（attendanceId，replaceUserId,hours）>)，noticeList(通知人员id列表，List<item=（userId）>)，firstApprovalRemark，secondApprovalRemark")
    @PostMapping("/approvalLeaveInfo")
    public ComResult approvalLeaveInfo(@RequestBody LeaveRecordInfoDto leaveRecordInfoDto) throws Exception {
        return appService.approvalLeaveInfo(leaveRecordInfoDto);
    }

    @ApiOperation(value = "人员信息查询（根据组织ID）", notes = "请求参数:id（必填，组织id）")
    @PostMapping("/queryUserInfoByGroupId")
    public ComResult queryUserInfoByGroupId(@RequestBody GroupInfoDto groupInfoDto) throws Exception {
        return appService.queryUserInfoByGroupId(groupInfoDto);
    }

    @ApiOperation(value = "查询下级组织信息（根据组织ID）", notes = "请求参数:id（必填，组织id）")
    @PostMapping("/querySubGroupByGroupId")
    public ComResult querySubGroupByGroupId(@RequestBody GroupInfoDto groupInfoDto) throws Exception {
        return appService.querySubGroupByGroupId(groupInfoDto);
    }

    @ApiOperation(value = "查询通知人员信息（根据组织、职级、姓名关键字）", notes = "请求参数:userName(可模糊查询),groupId,hrLevel")
    @PostMapping("/queryNoticeUserList")
    public ComResult queryNoticeUserList(@RequestBody UserDto userDto) throws Exception {
        return appService.queryUserInfo(userDto);
    }

    @ApiOperation(value = "查询替换人员信息", notes = "请求参数:attendanceId")
    @PostMapping("/queryReplaceUserList")
    public ComResult queryReplaceUserList(@RequestBody ChangeRecordInfoDto changeRecordInfoDto) throws Exception {
        return appService.queryReplaceUserList(changeRecordInfoDto);
    }

    /**
     * 个人中心
     */
    @ApiOperation(value = "查询推送信息", notes = "请求参数:current（必填，-1为查询全部），pageSize（必填，-1为查询全部）")
    @PostMapping("/queryMsg")
    public ComResult queryMsg(@RequestBody MsgDto msgDto) throws Exception {
        return appService.queryMsg(msgDto);
    }

    @ApiOperation(value = "查询待确认信息", notes = "请求参数:msgType(必填，消息类型：1-其他，2-考勤确认，3-排班确认，4-请假通知，5-请假审批，6-抽查)")
    @PostMapping("/queryUnConfirmInfo")
    public ComResult queryUnConfirmInfo(@RequestBody MsgDto msgDto) throws Exception {
        return appService.queryUnConfirmInfo(msgDto);
    }

    @ApiOperation(value = "查询个人资料", notes = "请求参数:id（必填，用户id）")
    @PostMapping("/queryPersonalInfo")
    public ComResult queryPersonalInfo(@RequestBody UserDto userDto) throws Exception {
        return appService.queryPersonalInfo(userDto);
    }

    @ApiOperation(value = "修改密码", notes = "请求参数:newPassword(必填)")
    @PostMapping("/editPwd")
    public ComResult editPwd(@RequestBody UserDto userDto) throws Exception {
        return appService.editPwd(userDto);
    }
}
