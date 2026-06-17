package com.chinaunicom.ams.controller;

import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.GroupInfoDto;
import com.chinaunicom.ams.dto.PersonnelDto;
import com.chinaunicom.ams.dto.UserDto;
import com.chinaunicom.ams.service.GroupInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/API/Personnel")
@Api(value = "PersonnelController", tags = "人事管理Controller")
public class PersonnelController {
    @Autowired
    private GroupInfoService groupInfoService;

    @ApiOperation(value = "新增组织信息", notes = "请求参数:groupName（必填）,groupLevel（必填）,groupCode,upperGroupId,isNeedExamine,examineUserId")
    @PostMapping("/addGroup")
    public ComResult addGroup(@RequestBody GroupInfoDto groupInfoDto) throws Exception {
        return groupInfoService.addGroupInfo(groupInfoDto);
    }

    @ApiOperation(value = "删除组织节点", notes = "请求参数:id（必填）")
    @PostMapping("/deleteGroup")
    public ComResult deleteGroup(@RequestBody GroupInfoDto groupInfoDto) throws Exception {
        return groupInfoService.deleteGroup(groupInfoDto);
    }

    @ApiOperation(value = "查询组织信息详情", notes = "请求参数:id（必填）")
    @PostMapping("/queryGroupInfoById")
    public ComResult queryGroupInfoById(@RequestBody GroupInfoDto groupInfoDto) throws Exception {
        return groupInfoService.queryGroupInfoById(groupInfoDto);
    }

    @ApiOperation(value = "组织列表查询(List)", notes = "请求参数:current（必填）,pageSize（必填）,groupName,groupLevel")
    @PostMapping("/listGroupInfo")
    public ComResult listGroupInfo(@RequestBody GroupInfoDto groupInfoDto) throws Exception {
        return groupInfoService.listGroupInfo(groupInfoDto);
    }

    @ApiOperation(value = "根据组织姓名查询组织信息(List)", notes = "groupName,groupLevel")
    @PostMapping("/listGroupByName")
    public ComResult listGroupByName(@RequestBody GroupInfoDto groupInfoDto) throws Exception {
        return groupInfoService.listGroupByName(groupInfoDto);
    }

    @ApiOperation(value = "编辑组织信息", notes = "请求参数:groupName（必填）,groupLevel（必填）,upperGroupId,isNeedExamine,examineUserId")
    @PostMapping("/editGroup")
    public ComResult editGroup(@RequestBody GroupInfoDto groupInfoDto) throws Exception {
        return groupInfoService.editGroup(groupInfoDto);
    }
}
