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
     * 组织列表查询
     * @param groupInfoDto
     * @return
     */
    ComResult listGroupInfo(GroupInfoDto groupInfoDto);

    /**
     * 根据组织名称查询组织信息
     * @param groupInfoDto
     * @return
     */
    ComResult listGroupByName(GroupInfoDto groupInfoDto);


}
