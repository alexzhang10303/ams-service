package com.chinaunicom.ams.service;

import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.OptionDto;
import com.chinaunicom.ams.dto.RoleDto;
import com.chinaunicom.ams.dto.UserRoleDto;
import com.chinaunicom.ams.entity.Role;
import com.chinaunicom.ams.model.LoginOptionModel;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 数据管理Service
 *
 * @author: alexzhang
 * @sice: Created by 2020-11-04 上午 08:36
 * @version: 1.0.0
 */
public interface DataService {

    /**
     * 删除菜单
     *
     * @param optionDto
     * @return
     */
    ComResult removeOption(OptionDto optionDto);

    /**
     * 新增菜单
     *
     * @param optionDto
     * @return
     */
    ComResult addOption(OptionDto optionDto);

    /**
     * 编辑菜单
     *
     * @param optionDto
     * @return
     */
    ComResult editOption(OptionDto optionDto);

    /**
     * 菜单分页
     *
     * @param
     * @return
     */
    ComResult queryOptionList();

    /**
     * 角色已分配菜单（树形）
     *
     * @param roleDto
     * @return
     */
    ComResult queryOptionAssignedList(RoleDto roleDto);

    /**
     * 角色已分配菜单
     *
     * @param roleDto
     * @return
     */
    ComResult queryRoleOptionList(RoleDto roleDto);

    /**
     * 角色列表
     *
     * @param roleDto
     * @return
     */
    ComResult queryRoleList(RoleDto roleDto);

    /**
     * 角色分配菜单
     *
     * @param roleDto
     * @return
     */
    ComResult assignOption(RoleDto roleDto);

    /**
     * 获取当前登陆用户的权限
     *
     * @param userId
     * @return
     */
    List<LoginOptionModel> selectUserOptions(Integer userId);

    /**
     * 新增角色
     *
     * @param roleDto
     * @return
     */
    ComResult addRole(RoleDto roleDto);

    /**
     * 编辑角色
     *
     * @param roleDto
     * @return
     */
    ComResult editRole(RoleDto roleDto);

    /**
     * 删除角色
     *
     * @param roleDto
     * @return
     */
    ComResult RemoveRole(RoleDto roleDto);

    /**
     * 用户分配角色
     *
     * @param userRoleDto
     * @return
     */
    ComResult assignRole(UserRoleDto userRoleDto);

    List<Role> selectUserRoles(Integer userId);
}
