package com.chinaunicom.ams.model;

import com.chinaunicom.ams.entity.ChangeRecordInfo;
import com.chinaunicom.ams.entity.LeaveRecordInfo;
import com.chinaunicom.ams.entity.UserMsgInfo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class LeaveRecordModel extends LeaveRecordInfo {

    private Long rowNum;

    private Long isEffective;

    private String leaveTypeDesc;

    private String isEffectiveDesc;

    private String firstApprovalUserName;

    private String firstApprovalStatusDesc;

    private String secondApprovalUserName;

    private String secondApprovalStatusDesc;

    private String leaveUserName;

    private String leaveUserHrNo;

    private Long leaveUserGroupId;

    private String leaveUserGroupName;

    private List<AppShiftModel> shiftList;

    private List<UserMsgInfo> noticeList;

    private Long approvalId;

    private Long approvalType;

    private Long userGroupId;

    //审批同意/拒绝
    private Long approvalStatus;
    //审批时间
    private LocalDateTime approvalDate;
    //审批备注
    private String approvalRemark;
}
