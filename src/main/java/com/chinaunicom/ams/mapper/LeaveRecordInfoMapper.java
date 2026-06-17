package com.chinaunicom.ams.mapper;

import com.chinaunicom.ams.common.page.IPageInfo;
import com.chinaunicom.ams.entity.LeaveRecordInfo;
import com.chinaunicom.ams.model.LeaveRecordModel;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;
@Repository
public interface LeaveRecordInfoMapper extends BaseMapper<LeaveRecordInfo> {

    /**
     * 查询待审批的假单
     */
    IPageInfo<LeaveRecordModel> selectNeedApprovalInfo(@Param("leave")LeaveRecordModel leave);

    /**
     * 查询假单详细信息
     */
    LeaveRecordModel selectLeaveInfo(@Param("leave")LeaveRecordModel leave);

    /**
     *审批（同意/拒绝）
     */
    int updateApprovalStatusSecond(@Param("leave")LeaveRecordModel leave);

    int updateApprovalStatusFirst(@Param("leave")LeaveRecordModel leave);
    /**
     * 查询请假历史信息
     *
     * @param leave
     * @return
     */
    IPageInfo<LeaveRecordModel> selectByCondition(@Param("leave")LeaveRecordModel leave);

    /**
     * 查询请假审批信息
     *
     * @param leave
     * @return
     */
    IPageInfo<LeaveRecordModel> selectApprovalInfoByCondition(@Param("leave")LeaveRecordModel leave);

}