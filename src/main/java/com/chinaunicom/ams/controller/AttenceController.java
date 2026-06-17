package com.chinaunicom.ams.controller;


import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.*;
import com.chinaunicom.ams.service.AttendanceService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;


/**
 * 考勤管理Controller
 *
 * @author: zhanzhen
 * @sice: Created by 2021-3-7 下午 10:20
 * @version: 1.0.0
 */
@RestController
@RequestMapping("/API/Attence")
@Api(value = "AttenceController", tags = "考勤管理Controller")
public class AttenceController {

    //排班/考勤确认

    @Autowired
    private AttendanceService attendanceService;

    @ApiOperation(value = "查询待审批的假单", notes = "请求参数:current（必填，-1为查询全部），pageSize（必填，-1为查询全部）,groupId,leaveTypeId,hrNo,userName")
    @PostMapping("/listLeave")
    public ComResult listLeave(@RequestBody LeaveRecordInfoDto leaveRecordInfoDto) throws Exception {
        return attendanceService.listLeave(leaveRecordInfoDto);
    }

    @ApiOperation(value = "获取假单详细信息", notes = "请求参数:id（必填）")
    @PostMapping("/queryLeave")
    public ComResult queryLeave(@RequestBody LeaveRecordInfoDto leaveRecordInfoDto) throws Exception {
        return attendanceService.queryLeave(leaveRecordInfoDto);
    }

    @ApiOperation(value = "审批假单（同意/不同意）", notes = "请求参数:id（必填），approvalDate（审批时间必填），approvalStatus（审批状态 同意/拒绝），approvalRemark（审批备注）")
    @PostMapping("/approveLeave")
    public ComResult approveLeave(@RequestBody LeaveRecordInfoDto leaveRecordInfoDto) throws Exception {
        return attendanceService.approveLeave(leaveRecordInfoDto);
    }


    @ApiOperation(value = "总体出勤情况查询", notes = "请求参数:current（必填），pageSize（必填）,startDate,endDate,hrNo,groupId,userName")
    @PostMapping("/attendanceList")
    public ComResult attendanceList(@RequestBody UserDto userDto) throws Exception {
        return attendanceService.attendanceList(userDto);
    }

    @ApiOperation(value = "个人出勤情况查询（单天）" , notes = "请求参数:id(必填),current（必填），pageSize（必填）,queryDate")
    @PostMapping("/attendanceQueryByDay")
    @ResponseBody
    public ComResult attendanceQueryByDay(@RequestBody UserDto userDto) throws IOException {
        return attendanceService.attendanceQueryByDay(userDto);
    }

    @ApiOperation(value = "个人出勤情况查询（汇总）" , notes = "请求参数:id(必填),startDate,endDate")
    @PostMapping("/attendanceQueryByTotal")
    @ResponseBody
    public ComResult attendanceQueryByTotal(@RequestBody UserDto userDto) throws IOException {
        return attendanceService.attendanceQueryByTotal(userDto);
    }

    @ApiOperation(value = "导出出勤情况", notes = "请求参数:current（必填）,pageSize（必填）,hrLevel，hrNo,userName，idCard,groupId，status,userNo")
    @PostMapping("/outputAttendance")
    public ComResult outputAttendance(@RequestBody UserDto userDto) throws Exception {
        return null;
    }

    @ApiOperation(value = "查询在岗保安人员", notes = "请求参数:current（必填）,pageSize（必填）,hrNo,groupId,userName")
    @PostMapping("/onguardSecurityQuery")
    public ComResult onguardSecurityQuery(@RequestBody UserDto userDto) throws Exception {
        return attendanceService.onguardSecurityQuery(userDto);
    }

    @ApiOperation(value = "考勤确认", notes = "请求参数:isAllSelected（必填，0-不全选，则需要送userIdList，confirmIdList，1-全选，需要送查询条件），userIdList，confirmIdList，startDate，endDate，customerId，stationId，teamId，groupId，attendanceConfirmStatus")
    @PostMapping("/attendanceConfirm")
    public ComResult attendanceConfirm(@RequestBody AttendanceRecordInfoDto attendanceRecordInfoDto) throws Exception {
        return attendanceService.attendanceConfirm(attendanceRecordInfoDto);
    }

    @ApiOperation(value = "考勤确认查询", notes = "请求参数:current（必填）,pageSize（必填）,id(考勤ID 必填),userId(必填),userName")
    @PostMapping("/attendanceConfirmQuery")
    public ComResult attendanceConfirmQuery(@RequestBody AttendanceRecordInfoDto attendanceRecordInfoDto) throws Exception {
        return attendanceService.attendanceConfirmQuery(attendanceRecordInfoDto);
    }

    @ApiOperation(value = "考勤班次对应点位轨迹查询", notes = "请求参数:id,userId")
    @PostMapping("/attendanceRealTimeQuery")
    public ComResult attendanceRealTimeQuery(@RequestBody AttendanceRecordInfoDto attendanceRecordInfoDto) throws Exception {
        return attendanceService.attendanceRealTimeQuery(attendanceRecordInfoDto);
    }

    @ApiOperation(value = "随机考勤", notes = "请求参数:userId（必填）,localRecordId（必填）")
    @PostMapping("/randomAttendance")
    public ComResult randomAttendance(@RequestBody RandomRecordInfoDto randomRecordInfoDto) throws Exception {
        return attendanceService.randomAttendance(randomRecordInfoDto);
    }

    @ApiOperation(value = "查询抽检结果和详情", notes = "请求参数:id（必填）,groupId（必填）")
    @PostMapping("/randomQuery")
    public ComResult randomQuery(@RequestBody RandomRecordInfoDto randomRecordInfoDto) throws Exception {
        return attendanceService.randomQuery(randomRecordInfoDto);
    }

}