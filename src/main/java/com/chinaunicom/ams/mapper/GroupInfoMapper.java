package com.chinaunicom.ams.mapper;

import com.chinaunicom.ams.common.page.IPageInfo;
import com.chinaunicom.ams.entity.GroupInfo;
import com.chinaunicom.ams.model.GroupInfoModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;

@Repository
public interface GroupInfoMapper extends BaseMapper<GroupInfo> {
    List<GroupInfoModel> queryGroupInfoByGroupId(@Param("groupId") Long groupId);

    IPageInfo<GroupInfoModel> listGroupInfo(@Param("group")GroupInfoModel model);

    GroupInfo selectUpperGroupInfoByGroupId(@Param("groupId")Long groupId);

    /**
     * 根据组织名称查询组织信息
     */
    List<GroupInfo> selectGroupInfoByName(@Param("group")GroupInfoModel model);

    /**
     * 查询组织信息(id,name)
     */
    List<GroupInfo> selectInfo(@Param("groupId")Long groupId);

    /**
     * 根据上级机构ID查询组织信息
     *
     * @param upperGroupId
     * @return
     */
    List<GroupInfo> selectGroupInfoByUpperGroupId(@Param("upperGroupId") Long upperGroupId);

    /**
     * 根据用户机构ID查询第一审批人
     *
     * @param groupId
     * @return
     */
    Long selectFirstApprovalUserIdByGroupId(@Param("groupId")Long groupId);

    /**
     * 根据用户机构ID查询第二审批人
     *
     * @param groupId
     * @return
     */
    Long selectSecondApprovalUserIdByGroupId(@Param("groupId")Long groupId);
}
