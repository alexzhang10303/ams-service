package com.chinaunicom.ams.controller;

import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.UserDto;
import com.chinaunicom.ams.service.BigScreenService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/API/BigScreen")
@Api(value = "BigScreenController", tags = "大屏显示Controller")
public class BigScreenController {
    @Autowired
    private BigScreenService bigScreenService;

    @ApiOperation(value = "大屏数据展示" , notes = "")
    @PostMapping("/bigScreenStatistics")
    @ResponseBody
    public ComResult bigScreenStatistics(@RequestBody UserDto userDto) throws IOException {
        return bigScreenService.bigScreenStatistics();
    }
}
