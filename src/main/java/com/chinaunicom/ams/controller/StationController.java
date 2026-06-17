package com.chinaunicom.ams.controller;

import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.CustomerDto;
import com.chinaunicom.ams.dto.StationDto;
import com.chinaunicom.ams.service.StationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 岗位管理Controller
 *
 * @author: zhanzhen
 * @version: 1.0.0
 */
@RestController
@RequestMapping("/API/Station")
@Api(value = "StationController", tags = "岗位管理Controller")
public class StationController {
    @Autowired
    private StationService stationService;

    @ApiOperation(value = "查询岗位信息", notes = "请求参数:stationName")
    @PostMapping("/queryStationInfo")
    public ComResult queryStationInfo(@RequestBody StationDto stationDto) throws Exception {
        return stationService.queryStationInfo(stationDto);
    }

    @ApiOperation(value = "岗位列表查询", notes = "请求参数:current（必填）,pageSize（必填）,customerId,stationName")
    @PostMapping("/listStationInfo")
    public ComResult listStationInfo(@RequestBody StationDto stationDto) throws Exception {
        return stationService.listStationInfo(stationDto);
    }

    @ApiOperation(value = "新建岗位信息", notes = "请求参数:stationName(必填)，customerId（必填），longitude（经度），latitude（纬度），remark")
    @PostMapping("/createStationInfo")
    public ComResult createStationInfo(@RequestBody StationDto stationDto) throws Exception {
        return stationService.addStationInfo(stationDto);
    }

    @ApiOperation(value = "修改岗位信息", notes = "请求参数:id(必填),stationName，customerId，longitude，latitude，remark")
    @PostMapping("/editStationInfo")
    public ComResult editStationInfo(@RequestBody StationDto stationDto) throws Exception {
        return stationService.editStation(stationDto);
    }

    @ApiOperation(value = "删除岗位信息", notes = "请求参数:id(必填)")
    @PostMapping("/deleteStationInfo")
    public ComResult deleteStationInfo(@RequestBody StationDto stationDto) throws Exception {
        return stationService.deleteStation(stationDto);
    }
}
