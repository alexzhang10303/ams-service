package com.chinaunicom.ams.controller;


import com.chinaunicom.ams.common.annotation.JwtIgnore;
import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.UserDto;
import com.chinaunicom.ams.dto.valid.ValidGroup;
import com.chinaunicom.ams.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;


/**
 * 用户管理Controller
 *
 * @author: zhanzhen
 * @sice: Created by 2021-3-7 下午 10:20
 * @version: 1.0.0
 */
@RestController
@RequestMapping("/API/User")
@Api(value = "UserController", tags = "用户管理Controller")
public class UserController {

    @Autowired
    private UserService userService;

    @JwtIgnore
    @ApiOperation(value = "用户登录", notes = "请求参数:loginNo（必填），password（必填）")
    @PostMapping("/login")
    public ComResult login(@Validated({ValidGroup.Login.class}) @RequestBody UserDto userDto) throws Exception {
        return userService.login(userDto);
    }

    @ApiOperation(value = "获取当前登陆用户")
    @PostMapping("/currentUser")
    public ComResult currentUser() throws Exception {
        return userService.currentUser();
    }

    @ApiOperation(value = "开启锁定", notes = "请求参数:id（必填），status（必填）")
    @PostMapping("/changeStatus")
    public ComResult changeStatus(@RequestBody UserDto userDto) throws Exception {
        return userService.changeStatus(userDto);
    }

    @ApiOperation(value = "重置密码", notes = "请求参数:id（必填）")
    @PostMapping("/resetPassword")
    public ComResult resetPassword(@RequestBody UserDto userDto) throws Exception {
        return userService.resetPassword(userDto);
    }

    @ApiOperation(value = "删除用户", notes = "请求参数:id（必填）")
    @PostMapping("/deleteUser")
    public ComResult deleteUser(@RequestBody UserDto userDto) throws Exception {
        return userService.deleteUser(userDto);
    }

    @ApiOperation(value = "修改密码", notes = "请求参数:id（必填）,oldPassword（必填），newPassword（必填）")
    @PostMapping("/editPassword")
    public ComResult editPassword(@RequestBody UserDto userDto) throws Exception {
        return userService.editPassword(userDto);
    }

    @ApiOperation(value = "创建用户(人员单个新增)", notes = "请求参数:loginNo（必填）,groupId（必填）,,userName（必填）,phone,idCard（必填）,hrNo（必填）,age,sex,hrLevel,status")
    @PostMapping("/createUser")
    public ComResult createUser(@RequestBody UserDto userDto) throws Exception {
        return userService.createUser(userDto);
    }

    @ApiOperation(value = "用户批量导入")
    @PostMapping("/importUser")
    @ResponseBody
    public ComResult importUser(@RequestParam("file") MultipartFile file) throws IOException {
        return userService.importUser(file);
    }

    @ApiOperation(value = "人员查询", notes = "请求参数:current（必填）,pageSize（必填）,hrLevel，hrNo,userName，idCard,groupId，status,userNo")
    @PostMapping("/list")
    public ComResult list(@RequestBody UserDto userDto) throws Exception {
        return userService.list(userDto);
    }

    @ApiOperation(value = "根据员工姓名查询员工信息", notes = "请求参数:userName")
    @PostMapping("/listUserByName")
    public ComResult listUserByName(@RequestBody UserDto userDto) throws Exception {
        return userService.listUserByName(userDto);
    }

    @ApiOperation(value = "修改保安所属机构", notes = "请求参数:id（必填）,groupId（必填）,userName（必填）,phone,idCard（必填）,hrNo（必填）,age,sex,hrLevel,status")
    @PostMapping("/editGroupId")
    public ComResult editGroupId(@RequestBody UserDto userDto) throws Exception {
        return userService.editGroupId(userDto);
    }

    @ApiOperation(value = "修改员工信息", notes = "请求参数:id（必填）,groupId（必填）,groupId（必填）,userName（必填）,phone,idCard（必填）,hrNo（必填）,age,sex,hrLevel,status")
    @PostMapping("/editUserInfo")
    public ComResult editUserInfo(@RequestBody UserDto userDto) throws Exception {
        return userService.editUser(userDto);
    }

    @ApiOperation(value = "查询个人驻点履历信息", notes = "请求参数:id（必填）")
    @PostMapping("/queryUserStationDetails")
    public ComResult queryUserStationDetails(@RequestBody UserDto userDto) throws Exception {
        return userService.queryUserStationDetails(userDto);
    }

}