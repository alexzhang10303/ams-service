package com.chinaunicom.ams.controller;


import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.CustomerDto;
import com.chinaunicom.ams.dto.StationDto;
import com.chinaunicom.ams.dto.TeamDto;
import com.chinaunicom.ams.service.SelectionService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 下拉菜单Controller
 *
 * @author: alexzhang
 * @sice: Created by 2021-3-17 下午 10:20
 * @version: 1.0.0
 */
@RestController
@RequestMapping("/API/SelectionController")
@Api(value = "SelectionController", tags = "下拉菜单Controller")
public class SelectionController {

    @Autowired
    private SelectionService selectionService;

    @ApiOperation(value = "查询组织层级", notes = "请求参数:")
    @PostMapping("/queryGroupLevel")
    public ComResult queryGroupLevel() throws Exception {
        return selectionService.queryGroupLevel();
    }

    @ApiOperation(value = "查询组织信息(本级+子级)", notes = "请求参数:")
    @PostMapping("/queryGroupInfo")
    public ComResult queryGroupInfo() throws Exception {
        return selectionService.queryGroupInfo();
    }

    @ApiOperation(value = "查询假别", notes = "请求参数:")
    @PostMapping("/queryLeaveType")
    public ComResult queryLeaveType() throws Exception {
        return selectionService.queryLeaveType();
    }

    @ApiOperation(value = "查询职级", notes = "请求参数:")
    @PostMapping("/queryHrLeaveType")
    public ComResult queryHrLeaveType() throws Exception {
        return selectionService.queryHrLeaveType();
    }

    @ApiOperation(value = "查询排班确认状态", notes = "请求参数:")
    @PostMapping("/queryTeamConfirmStatus")
    public ComResult queryTeamConfirmStatus() throws Exception {
        return selectionService.queryTeamConfirmStatus();
    }

    @ApiOperation(value = "查询考勤确认状态", notes = "请求参数:")
    @PostMapping("/queryAttendanceConfirmStatus")
    public ComResult queryAttendanceConfirmStatus() throws Exception {
        return selectionService.queryAttendanceConfirmStatus();
    }

    @ApiOperation(value = "查询排班类型", notes = "请求参数:")
    @PostMapping("/queryAttendanceRecordType")
    public ComResult queryAttendanceRecordType() throws Exception {
        return selectionService.queryAttendanceRecordType();
    }

    @ApiOperation(value = "查询可用驻点信息", notes = "请求参数:groupId")
    @PostMapping("/queryCustomer")
    public ComResult queryCustomer(@RequestBody CustomerDto customerDto) throws Exception {
        return selectionService.queryCustomer(customerDto);
    }

    @ApiOperation(value = "查询可用岗位信息", notes = "请求参数:customerId")
    @PostMapping("/queryStation")
    public ComResult queryStation(@RequestBody StationDto stationDto) throws Exception {
        return selectionService.queryStation(stationDto);
    }

    @ApiOperation(value = "查询可用班组信息", notes = "请求参数:stationId")
    @PostMapping("/queryTeam")
    public ComResult queryTeam(@RequestBody TeamDto teamDto) throws Exception {
        return selectionService.queryTeam(teamDto);
    }
}
