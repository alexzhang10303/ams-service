package com.chinaunicom.ams.controller;

import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.GroupInfoDto;
import com.chinaunicom.ams.dto.PersonnelDto;
import com.chinaunicom.ams.dto.UserDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/API/Personnel")
@Api(value = "PersonnelController", tags = "人事管理Controller")
public class PersonnelController {
    @ApiOperation(value = "新增组织信息", notes = "请求参数:groupName（必填）,groupLevel（必填）,upperGroupId,isNeedExamine,examineUserId")
    @PostMapping("/addGroup")
    public ComResult addGroup( @RequestBody GroupInfoDto groupInfoDto) throws Exception {
        return null;
    }

    @ApiOperation(value = "删除组织节点", notes = "请求参数:id（必填）")
    @PostMapping("/deleteGroup")
    public ComResult deleteGroup( @RequestBody GroupInfoDto groupInfoDto) throws Exception {
        return null;
    }

    @ApiOperation(value = "查询组织信息", notes = "请求参数:id（必填）")
    @PostMapping("/queryGroupInfoById")
    public ComResult queryGroupInfoById( @RequestBody GroupInfoDto groupInfoDto) throws Exception {
        return null;
    }

    @ApiOperation(value = "编辑组织信息", notes = "请求参数:groupName（必填）,groupLevel（必填）,upperGroupId,isNeedExamine,examineUserId")
    @PostMapping("/editGroup")
    public ComResult editGroup( @RequestBody GroupInfoDto groupInfoDto) throws Exception {
        return null;
    }

    @ApiOperation(value = "修改保安所属机构", notes = "请求参数:id（必填）,groupId（必填）")
    @PostMapping("/editGroupId")
    public ComResult editGroupId( @RequestBody UserDto userDto) throws Exception {
        return null;
    }


}
