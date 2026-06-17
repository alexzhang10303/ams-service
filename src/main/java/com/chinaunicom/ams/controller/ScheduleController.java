package com.chinaunicom.ams.controller;

import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.CustomerDto;
import com.chinaunicom.ams.service.ScheduleService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * 排班管理Controller
 *
 * @author: alexzhang
 * @sice: Created by 2021-3-17 下午 10:20
 * @version: 1.0.0
 */
@RestController
@RequestMapping("/API/Schedule")
@Api(value = "ScheduleController", tags = "排班管理Controller")
public class ScheduleController {

    @Autowired
    private ScheduleService scheduleService;

    @ApiOperation(value = "查询驻点(客户)信息", notes = "请求参数:customerName")
    @PostMapping("/queryCustomerInfo")
    public ComResult queryCustomerInfo(@RequestBody CustomerDto customerDto) throws Exception {
        return scheduleService.queryCustomerInfo(customerDto);
    }

    @ApiOperation(value = "查询驻点(客户)信息列表", notes = "请求参数:current（必填）,pageSize（必填）,groupId,customerName")
    @PostMapping("/listCustomerInfo")
    public ComResult listCustomerInfo(@RequestBody CustomerDto customerDto) throws Exception {
        return scheduleService.listCustomerInfo(customerDto);
    }

    @ApiOperation(value = "新建驻点(客户)信息", notes = "请求参数:customerName(必填)，groupId（必填），longitude（经度），latitude（纬度），remark")
    @PostMapping("/createCustomerInfo")
    public ComResult createCustomerInfo(@RequestBody CustomerDto customerDto) throws Exception {
        return scheduleService.addCustomerInfo(customerDto);
    }

    @ApiOperation(value = "修改驻点(客户)信息", notes = "请求参数:id(必填),customerName，groupId，longitude，latitude，remark")
    @PostMapping("/editCustomerInfo")
    public ComResult editCustomerInfo(@RequestBody CustomerDto customerDto) throws Exception {
        return scheduleService.editCustomer(customerDto);
    }

    @ApiOperation(value = "删除驻点(客户)信息", notes = "请求参数:id(必填)")
    @PostMapping("/deleteCustomerInfo")
    public ComResult deleteCustomerInfo(@RequestBody CustomerDto customerDto) throws Exception {
        return scheduleService.deleteCustomer(customerDto);
    }

    @ApiOperation(value = "地图搜索驻点(客户)信息", notes = "请求参数:query（必填，关键字），region（必填，行政区域）")
    @PostMapping("/queryMapInfo")
    public ComResult queryMapInfo(@RequestBody CustomerDto customerDto) throws Exception {
        return scheduleService.queryMapInfo(customerDto);
    }
}
