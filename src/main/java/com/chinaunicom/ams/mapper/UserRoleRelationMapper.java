package com.chinaunicom.ams.mapper;

import com.chinaunicom.ams.entity.Role;
import com.chinaunicom.ams.entity.UserRoleRelation;
import com.chinaunicom.ams.model.RoleModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;


@Repository
public interface UserRoleRelationMapper extends BaseMapper<UserRoleRelation> {
    void deleteByUserId(@Param("userId") Integer userId);

    void insertBatch(@Param("list") List<UserRoleRelation> userRoleRelations);

    List<Role> selectUserRoles(@Param("userId") Integer userId);
}