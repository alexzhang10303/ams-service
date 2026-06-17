package com.chinaunicom.ams.mapper;

import com.chinaunicom.ams.entity.RoleOptionRelation;
import com.chinaunicom.ams.model.LoginOptionModel;
import com.chinaunicom.ams.model.OptionRoleAssignedModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;


@Repository
public interface RoleOptionRelationMapper extends BaseMapper<RoleOptionRelation> {
    List<OptionRoleAssignedModel> queryOptionAssignedList(@Param("roleId") Integer roleId);

    void deleteByRoleId(@Param("roleId") Integer roleId);

    void insertBatch(@Param("list") List<RoleOptionRelation> optionTypeRelations);

    /**
     * 查询用户操作权限
     *
     * @param userId
     * @return
     */
    List<LoginOptionModel> selectUserOptions(@Param("userId") Integer userId);

    List<LoginOptionModel> selectOptionsByPId(@Param("pId") Integer pId);

    List<RoleOptionRelation> selectOptionByRoleId(@Param("roleId") Integer roleId);

    LoginOptionModel selectOptionById(@Param("id") Integer id);
}