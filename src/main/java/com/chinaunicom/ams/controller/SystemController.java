package com.chinaunicom.ams.controller;

import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.AnnualLeaveInfoDto;
import com.chinaunicom.ams.dto.StationDto;
import com.chinaunicom.ams.dto.SystemInfoDto;
import com.chinaunicom.ams.entity.SystemInfo;
import com.chinaunicom.ams.service.StationService;
import com.chinaunicom.ams.service.SystemService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * 系统设置Controller
 *
 * @author: alexzhang
 * @sice: Created by 2021-5-17 下午 20:20
 * @version: 1.0.0
 */
@RestController
@RequestMapping("/API/System")
@Api(value = "SystemController", tags = "系统设置Controller")
public class SystemController {

    @Autowired
    private SystemService systemService;


    @ApiOperation(value = "查询年假信息", notes = "请求参数:current（必填）,pageSize（必填）,hrNo,userName,groupId,year(yyyy),status(1-可用，2-作废)")
    @PostMapping("/queryAnnualLeaveInfo")
    public ComResult queryAnnualLeaveInfo(@RequestBody AnnualLeaveInfoDto annualLeaveInfoDto) throws Exception {
        return systemService.queryAnnualLeaveInfo(annualLeaveInfoDto);
    }

    @ApiOperation(value = "年假信息导入")
    @PostMapping("/importAnnualLeaveInfo")
    @ResponseBody
    public ComResult importAnnualLeaveInfo(@RequestParam("file") MultipartFile file) throws IOException {
        return systemService.importAnnualLeaveInfo(file);
    }

    @ApiOperation(value = "年假信息修改", notes = "请求参数:id(必填),annualLeave,usedCount,year(yyyy),expiringDate（yyyy-mm-dd）,status(1-可用，2-作废)")
    @PostMapping("/editAnnualLeaveInfo")
    public ComResult editAnnualLeaveInfo(@RequestBody AnnualLeaveInfoDto annualLeaveInfoDto) throws Exception {
        return systemService.editAnnualLeaveInfo(annualLeaveInfoDto);
    }


    @ApiOperation(value = "系统参数查询", notes = "请求参数:")
    @PostMapping("/querySystemParam")
    public ComResult querySystemParam(@RequestBody SystemInfoDto systemInfoDto) throws Exception {
        return systemService.querySystemParam(systemInfoDto);
    }

    @ApiOperation(value = "系统参数修改", notes = "请求参数:radius（米），dutyLeadTimeMinute（分钟），effectiveRadius（米），uploadStepMinute（分钟），needLiving（0-不需要，1-需要）")
    @PostMapping("/editSystemParam")
    public ComResult editSystemParam(@RequestBody SystemInfoDto systemInfoDto) throws Exception {
        return systemService.editSystemParam(systemInfoDto);
    }
}
