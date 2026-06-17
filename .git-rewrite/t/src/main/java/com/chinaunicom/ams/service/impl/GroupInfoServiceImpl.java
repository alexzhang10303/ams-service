package com.chinaunicom.ams.service.impl;

import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.GroupInfoDto;
import com.chinaunicom.ams.dto.UserDto;
import com.chinaunicom.ams.entity.GroupInfo;
import com.chinaunicom.ams.service.GroupInfoService;

public class GroupInfoServiceImpl implements GroupInfoService {
    @Override
    public ComResult addGroupInfo(GroupInfoDto groupInfoDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("创建成功!").build();
        GroupInfo groupInfo = new GroupInfo();
        groupInfo.setGroupName(groupInfoDto.getGroupName());
        groupInfo.setGroupLevel(groupInfoDto.getGroupLevel());
        groupInfo.setUpperGroupId(groupInfoDto.getUpperGroupId());

        return null;
    }

    @Override
    public ComResult editGroup(GroupInfoDto groupInfoDto) {
        return null;
    }

    @Override
    public ComResult queryGroupInfoById(GroupInfoDto groupInfoDto) {
        return null;
    }

    @Override
    public ComResult deleteGroup(GroupInfoDto groupInfoDto) {
        return null;
    }

    @Override
    public ComResult editGroupId(UserDto userDto) {
        return null;
    }
}
