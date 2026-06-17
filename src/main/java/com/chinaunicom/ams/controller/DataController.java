package com.chinaunicom.ams.controller;

import com.chinaunicom.ams.common.annotation.JwtIgnore;
import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.OptionDto;
import com.chinaunicom.ams.dto.RoleDto;
import com.chinaunicom.ams.dto.UserRoleDto;
import com.chinaunicom.ams.dto.valid.ValidGroup;
import com.chinaunicom.ams.service.DataService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @description: 数据管理Controller
 * @date: 2021-05-30 14:17
 * @author: Caozhitong
 * @copyright: 2021, All Rights Reserved.
 */
@RestController
@RequestMapping("/API/DataCenter")
@Api(value = "DataController", tags = "数据管理Controller")
public class DataController {

    @Autowired
    private DataService dataService;


    @ApiOperation(value = "加载角色分配菜单列表(树形)", notes = "请求参数: id")
    @PostMapping("/option/assignedList")
    public ComResult optionAssignedList(@Validated({ValidGroup.RoleAssignedList.class}) @RequestBody RoleDto roleDto) {
        return dataService.queryOptionAssignedList(roleDto);
    }

    @ApiOperation(value = "加载系统全量菜单列表", notes = "请求参数: ")
    @PostMapping("/option/allOptionList")
    public ComResult allOptionList() {
        return dataService.queryOptionList();
    }

    @ApiOperation(value = "查询角色已配置菜单列表", notes = "请求参数: id")
    @PostMapping("/option/roleOptionList")
    public ComResult roleOptionList(@RequestBody RoleDto roleDto) {
        return dataService.queryRoleOptionList(roleDto);
    }

    @ApiOperation(value = "编辑菜单", notes = "请求参数: id,detail,url,component,levelStep")
    @PostMapping("/option/edit")
    public ComResult optionEdit(@Validated({ValidGroup.OptionEdit.class}) @RequestBody OptionDto optionDto) {
        return dataService.editOption(optionDto);
    }

    @ApiOperation(value = "增加菜单", notes = "请求参数: detail,url,component,levelStep")
    @PostMapping("/option/add")
    public ComResult optionAdd(@Validated({ValidGroup.OptionAdd.class}) @RequestBody OptionDto optionDto) {
        return dataService.addOption(optionDto);
    }

    @ApiOperation(value = "删除菜单", notes = "请求参数: id")
    @PostMapping("/option/remove")
    public ComResult optionRemove(@Validated({ValidGroup.OptionEdit.class}) @RequestBody OptionDto optionDto) {
        return dataService.removeOption(optionDto);
    }

    @ApiOperation(value = "编辑角色", notes = "请求参数: id,name")
    @PostMapping("/role/edit")
    public ComResult roleEdit(@Validated({ValidGroup.RoleEdit.class}) @RequestBody RoleDto roleDto) {
        return dataService.editRole(roleDto);
    }

    @ApiOperation(value = "增加角色", notes = "请求参数: name")
    @PostMapping("/role/add")
    public ComResult roleAdd(@Validated({ValidGroup.RoleAdd.class}) @RequestBody RoleDto roleDto) {
        return dataService.addRole(roleDto);
    }

    @ApiOperation(value = "删除角色", notes = "请求参数: Id")
    @PostMapping("/role/remove")
    public ComResult roleRemove(@Validated({ValidGroup.RoleRemove.class}) @RequestBody RoleDto roleDto) {
        return dataService.RemoveRole(roleDto);
    }

    @ApiOperation(value = "角色列表")
    @PostMapping("/role/list")
    public ComResult roleList(@RequestBody RoleDto roleDto) {
        return dataService.queryRoleList(roleDto);
    }

    @ApiOperation(value = "角色分配菜单", notes = "{\"id\": 角色Id, \"optionList\": [{\"id\": 菜单Id}]}")
    @PostMapping("/role/assignOption")
    public ComResult assignOption(@Validated({ValidGroup.RoleOption.class}) @RequestBody RoleDto roleDto) {
        return dataService.assignOption(roleDto);
    }

    @ApiOperation(value = "用户分配角色", notes = "{\"userId\": 用户Id, \"roleIds\": [{\"roleId\": 角色Id}]}")
    @PostMapping("/user/role/createRelation")
    public ComResult userRoleRelation(@Validated({ValidGroup.UserRoleRelation.class}) @RequestBody UserRoleDto userRoleDto) {
        return dataService.assignRole(userRoleDto);
    }

}
