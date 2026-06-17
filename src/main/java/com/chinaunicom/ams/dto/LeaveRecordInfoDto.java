package com.chinaunicom.ams.dto;

import com.chinaunicom.ams.common.page.PageDto;
import com.chinaunicom.ams.entity.ChangeRecordInfo;
import com.chinaunicom.ams.entity.UserMsgInfo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class LeaveRecordInfoDto extends PageDto {
    @ApiModelProperty(value = " id 类型Long")
    private Long id;

    @ApiModelProperty(value = " 请假用户ID 类型Long")
    private Long leaveRecordId;

    @ApiModelProperty(value = " 假别ID 类型Long")
    private Long leaveTypeId;

    @ApiModelProperty(value = " 请假原因 类型String")
    private String reason;

    @ApiModelProperty(value = " 请假开始时间 类型String")
    private String startDate;

    @ApiModelProperty(value = " 请假结束时间 类型String")
    private String endDate;

    @ApiModelProperty(value = " 请假工时 类型Long")
    private String hours;

    @ApiModelProperty(value = " 创建时间 类型LocalDateTime")
    private LocalDateTime createDate;

    @ApiModelProperty(value = " 一级审批用户ID 类型Long")
    private Long firstApprovalId;

    @ApiModelProperty(value = " 一级审批时间 类型LocalDateTime")
    private LocalDateTime firstApprovalDate;

    @ApiModelProperty(value = " 一级审批状态：1-未审批，2-同意，3-拒绝 类型Long")
    private Long firstApprovalStatus;

    @ApiModelProperty(value = " 一级审批备注 类型String")
    private String firstApprovalRemark;

    @ApiModelProperty(value = " 二级审批用户ID 类型Long")
    private Long secondApprovalId;

    @ApiModelProperty(value = " 二级审批时间 类型LocalDateTime")
    private LocalDateTime secondApprovalDate;

    @ApiModelProperty(value = " 二级审批状态：1-未审批，2-同意，3-拒绝 类型Long")
    private Long secondApprovalStatus;

    @ApiModelProperty(value = " 二级审批备注 类型String")
    private String secondApprovalRemark;

    @ApiModelProperty(value = " 是否生效标志：1-未生效，2-已生效 类型Long")
    private Long isEffective;

    @ApiModelProperty(value = " 审批时间 类型LocalDateTime")
    private LocalDateTime approvalDate;

    @ApiModelProperty(value = " 审批状态：1-未审批，2-同意，3-拒绝 类型Long")
    private Long approvalStatus;

    @ApiModelProperty(value = " 审批类型：1-未审批，2-已审批 类型Long")
    private Long approvalType;

    @ApiModelProperty(value = " 审批备注 类型String")
    private String approvalRemark;


    @ApiModelProperty(value = " 调班单 类型List<Long>")
    private List<ChangeRecordInfo> shiftList;

    @ApiModelProperty(value = " 通知人员ID 类型List<Long>")
    private List<UserMsgInfo> noticeList;

    @ApiModelProperty(value = " 所属单位ID 类型Long")
    private Long groupId;

    @ApiModelProperty(value = " 员工编号 类型String")
    private String hrNo;

    @ApiModelProperty(value = " 请假员工姓名 类型String")
    private String userName;

}
