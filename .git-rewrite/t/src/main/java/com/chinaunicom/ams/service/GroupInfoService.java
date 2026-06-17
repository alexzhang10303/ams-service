package com.chinaunicom.ams.service;

import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.GroupInfoDto;
import com.chinaunicom.ams.dto.UserDto;

public interface GroupInfoService {
    /**
     * 新增组织信息
     * @param groupInfoDto
     * @return
     */
    ComResult addGroupInfo(GroupInfoDto groupInfoDto);

    /**
     * 编辑组织信息
     * @param groupInfoDto
     * @return
     */
    ComResult editGroup(GroupInfoDto groupInfoDto);

    /**
     * 查询组织信息
     * @param groupInfoDto
     * @return
     */
    ComResult queryGroupInfoById(GroupInfoDto groupInfoDto);

    /**
     * 删除组织节点
     * @param groupInfoDto
     * @return
     */
    ComResult deleteGroup(GroupInfoDto groupInfoDto);

    /**
     * 修改保安所属机构
     * @param userDto
     * @return
     */
    ComResult editGroupId(UserDto userDto);

}
