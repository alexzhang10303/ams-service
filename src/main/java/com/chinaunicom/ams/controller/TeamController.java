package com.chinaunicom.ams.controller;

import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.AttendanceRecordInfoDto;
import com.chinaunicom.ams.dto.StationDto;
import com.chinaunicom.ams.dto.TeamDto;
import com.chinaunicom.ams.service.StationService;
import com.chinaunicom.ams.service.TeamService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * 岗位管理Controller
 *
 * @author: zhanzhen
 * @version: 1.0.0
 */
@RestController
@RequestMapping("/API/Team")
@Api(value = "TeamController", tags = "班组管理Controller")
public class TeamController {
    @Autowired
    private TeamService teamService;

    @ApiOperation(value = "班组信息新增人员列表查询", notes = "请求参数:current（必填）,pageSize（必填）,teamDateStr（排班日期）,startTimeStr（开始时间），endTimeStr（结束时间）,groupId")
    @PostMapping("/userList")
    public ComResult userList(@RequestBody TeamDto teamDto) throws Exception {
        return teamService.userList(teamDto);
    }

    @ApiOperation(value = "个人排班详情查询", notes = "请求参数:current（必填）,pageSize（必填）,teamDateStr，userId")
    @PostMapping("/userAttendanceList")
    public ComResult userAttendanceList(@RequestBody AttendanceRecordInfoDto attendanceRecordInfoDto) throws Exception {
        return teamService.userAttendanceList(attendanceRecordInfoDto);
    }

    @ApiOperation(value = "排班信息查询（单天）", notes = "请求参数:userId(必填),teamDateStr（必填）,current（必填），pageSize（必填）")
    @PostMapping("/queryTeamByDay")
    public ComResult queryTeamByDay(@RequestBody AttendanceRecordInfoDto attendanceRecordInfoDto) throws Exception {
        return teamService.queryTeamByDay(attendanceRecordInfoDto);
    }

    @ApiOperation(value = "排班信息查询（汇总）", notes = "请求参数:id(必填),startDate,endDate")
    @PostMapping("/queryTeamByTotal")
    public ComResult queryTeamByTotal(@RequestBody AttendanceRecordInfoDto attendanceRecordInfoDto) throws Exception {
        return teamService.queryTeamByTotal(attendanceRecordInfoDto);
    }


    @ApiOperation(value = "排班信息统计", notes = "请求参数:teamDateStr，groupId,customerId（驻点ID），stationId（岗位ID），teamID（班组ID），userName")
    @PostMapping("/attendanceStatistics")
    public ComResult attendanceStatistics(@RequestBody AttendanceRecordInfoDto attendanceRecordInfoDto) throws Exception {
        return teamService.attendanceStatistics(attendanceRecordInfoDto);
    }


    @ApiOperation(value = "查询班组信息详情", notes = "请求参数:id(必填)，teamDateStr")
    @PostMapping("/queryTeamInfo")
    public ComResult queryTeamInfo(@RequestBody TeamDto teamDto) throws Exception {
        return teamService.queryTeamInfo(teamDto);
    }

    @ApiOperation(value = "查询班组信息列表", notes = "请求参数:current（必填）,pageSize（必填）,customerId,stationId")
    @PostMapping("/listTeamInfo")
    public ComResult listTeamInfo(@RequestBody TeamDto teamDto) throws Exception {
        return teamService.listTeamInfo(teamDto);
    }

    @ApiOperation(value = "新建班组信息", notes = "请求参数:teamName(必填)，stationId（必填），hours（必填），startTime（开始时间），endTime（结束时间），isCheck（必填，1-是，0-否），remark")
    @PostMapping("/createTeamInfo")
    public ComResult createTeamInfo(@RequestBody TeamDto teamDto) throws Exception {
        return teamService.addTeamInfo(teamDto);
    }

    @ApiOperation(value = "修改班组信息", notes = "请求参数:id(必填),teamName，stationId，startTime，endTime，remark")
    @PostMapping("/editTeamInfo")
    public ComResult editTeamInfo(@RequestBody TeamDto teamDto) throws Exception {
        return teamService.editTeam(teamDto);
    }

    @ApiOperation(value = "移除排班信息", notes = "请求参数:userId(必填),teamId,teamDateStr")
    @PostMapping("/deleteAttendanceInfo")
    public ComResult deleteAttendanceInfo(@RequestBody AttendanceRecordInfoDto attendanceRecordInfoDto) throws Exception {
        return teamService.deleteAttendanceInfo(attendanceRecordInfoDto);
    }

    @ApiOperation(value = "删除班组", notes = "请求参数:id(必填)")
    @PostMapping("/deleteTeamInfo")
    public ComResult deleteTeamInfo(@RequestBody TeamDto teamDto) throws Exception {
        return teamService.deleteTeam(teamDto);
    }

    @ApiOperation(value = "排班", notes = "请求参数:userIdList(必填)，teamId（必填），teamDateStr（排班日期），recordType（排班类型），hours（工时）")
    @PostMapping("/scheduling")
    public ComResult scheduling(@RequestBody AttendanceRecordInfoDto attendanceRecordInfoDto) throws Exception {
        return teamService.scheduling(attendanceRecordInfoDto);
    }

    @ApiOperation(value = "排班下发确认", notes = "请求参数:isAllSelected（必填，0-不全选，则需要送userIdList，confirmIdList，1-全选，需要送查询条件），userIdList，confirmIdList，startDate，endDate，customerId，stationId，teamId，groupId，teamConfirmStatus")
    @PostMapping("/scheduleConfirm")
    public ComResult scheduleConfirm(@RequestBody AttendanceRecordInfoDto attendanceRecordInfoDto) throws Exception {
        return teamService.scheduleConfirm(attendanceRecordInfoDto);
    }

    @ApiOperation(value = "排班预览查询", notes = "请求参数:current（必填）,pageSize（必填）,startDate，endDate，userName,customerId，stationId，teamId，groupId，teamConfirmStatus,recordType,importName,importStartDate，importEndDate")
    @PostMapping("/scheduleQuery")
    public ComResult scheduleQuery(@RequestBody AttendanceRecordInfoDto attendanceRecordInfoDto) throws Exception {
        return teamService.scheduleQuery(attendanceRecordInfoDto);
    }

    @ApiOperation(value = "排班删除", notes = "请求参数:shiftList（必填，<item = id，排班查询清单的id>） ")
    @PostMapping("/scheduleDelete")
    public ComResult scheduleDelete(@RequestBody AttendanceRecordInfoDto attendanceRecordInfoDto) throws Exception {
        return teamService.scheduleDelete(attendanceRecordInfoDto);
    }

    @ApiOperation(value = "调班", notes = "请求参数:userId(必填)，teamId（必填），teamDate（排班日期），recordType（排班类型）")
    @PostMapping("/changeShift")
    public ComResult changeShift(@RequestBody AttendanceRecordInfoDto attendanceRecordInfoDto) throws Exception {
        return teamService.changeShift(attendanceRecordInfoDto);
    }

    @ApiOperation(value = "排班批量导入", notes = "请求参数:month（排班月份，yyyy-mm）")
    @PostMapping("/scheduleBatchImport")
    public ComResult scheduleBatchImport(@RequestParam("month") String month, @RequestParam("file") MultipartFile file) throws Exception {
        return teamService.scheduleBatchImport(month,file);
    }
}
