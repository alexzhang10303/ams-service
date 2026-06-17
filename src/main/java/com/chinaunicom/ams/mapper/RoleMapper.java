package com.chinaunicom.ams.mapper;

import com.chinaunicom.ams.common.page.IPageInfo;
import com.chinaunicom.ams.entity.Role;
import com.chinaunicom.ams.model.RoleModel;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;


@Repository
public interface RoleMapper extends BaseMapper<Role> {

    IPageInfo<RoleModel> queryRoleList(RoleModel roleModel);
}