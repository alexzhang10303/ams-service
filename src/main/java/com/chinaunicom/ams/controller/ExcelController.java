package com.chinaunicom.ams.controller;

import com.chinaunicom.ams.common.util.JwtTokenUtil;
import com.chinaunicom.ams.dto.UserDto;
import com.chinaunicom.ams.service.ExcelService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 报表管理Controller
 *
 * @author: zhanzhen
 * @sice: Created by 2020-11-06 上午 08:36
 * @version: 1.0.0
 */
@RestController
@RequestMapping("/API/Excel")
@Api(value = "ExcelController", tags = "报表Controller")
public class ExcelController {
    @Autowired
    private ExcelService excelService;

    @ApiOperation(value = "随机考勤报表", notes = "请求参数: startDate,endDate,groupId")
    @PostMapping("/exportRandom")
    @ResponseBody
    public void exportRandom(@RequestBody UserDto userDto, HttpServletResponse response) throws IOException {
//        giftDto.setPageSize(-1);
        excelService.exportRandom(userDto, response);
    }

    @ApiOperation(value = "打卡情况报表（原驻点报表接口）", notes = "请求参数: groupId，startDate,endDate,userName")
    @PostMapping("/exportStation")
    @ResponseBody
    public void exportStation(@RequestBody UserDto userDto, HttpServletResponse response) throws IOException {
//        giftDto.setPageSize(-1);
        if (userDto.getGroupId() == null) {
            userDto.setGroupId(JwtTokenUtil.getGlobalGroupId());
        }
        excelService.exportStation(userDto, response);
    }

    @ApiOperation(value = "月度考勤报表", notes = "请求参数:current（必填），pageSize（必填）,startDate,endDate,hrNo,groupId,userName")
    @PostMapping("/exportAttendanceOfMonth")
    public void exportAttendanceOfMonth(@RequestBody UserDto userDto, HttpServletResponse response) throws Exception {
        excelService.exportAttendanceOfMonth(userDto, response);
    }

    @ApiOperation(value = "出勤报表", notes = "请求参数:startDate（必填，yyyy-mm-dd）,endDate（必填，yyyy-mm-dd），groupId,userName")
    @PostMapping("/exportAttendanceReport")
    public void exportAttendanceReport(@RequestBody UserDto userDto, HttpServletResponse response) throws Exception {
        if(userDto.getGroupId() != null){
            userDto.setGroupId(JwtTokenUtil.getGlobalGroupId());
        }
        excelService.exportAttendanceReport(userDto, response);
    }

    @ApiOperation(value = "月度请假报表", notes = "请求参数:startDate,endDate")
    @PostMapping("/exportLeaveOfMonth")
    public void exportLeaveOfMonth(@RequestBody UserDto userDto, HttpServletResponse response) throws Exception {
        excelService.exportLeaveMonth(userDto, response);
    }

    @ApiOperation(value = "排班情况报表", notes = "请求参数:queryDate(必填，月份，yyyy-mm),groupId,userName")
    @PostMapping("/exportTeamReport")
    public void exportTeamReport(@RequestBody UserDto userDto, HttpServletResponse response) throws Exception {
        if (userDto.getGroupId() == null) {
            userDto.setGroupId(JwtTokenUtil.getGlobalGroupId());
        }
        excelService.exportTeamReport(userDto, response);
    }
}
