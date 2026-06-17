package com.chinaunicom.ams.entity;

import com.chinaunicom.ams.common.page.PageModel;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import javax.persistence.*;
@Data
@Table(name = "tb_leave_record_info")
public class LeaveRecordInfo extends PageModel implements Serializable {
    /**
     * 主键ID
     */
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 请假用户ID
     */
    @Column(name = "LEAVE_USER_ID")
    private Long leaveUserId;

    /**
     * 假别ID
     */
    @Column(name = "LEAVE_TYPE_ID")
    private Long leaveTypeId;

    /**
     * 请假原因
     */
    @Column(name = "LEAVE_REASON")
    private String leaveReason;

    /**
     * 请假开始时间
     */
    @Column(name = "START_DATE")
    private LocalDateTime startDate;

    /**
     * 请假结束时间
     */
    @Column(name = "END_DATE")
    private LocalDateTime endDate;

    /**
     * 请假工时
     */
    @Column(name = "HOURS")
    private BigDecimal hours;

    /**
     * 创建时间
     */
    @Column(name = "CREATE_DATE")
    private LocalDateTime createDate;

    /**
     * 一级审批用户ID
     */
    @Column(name = "FIRST_APPROVAL_ID")
    private Long firstApprovalId;

    /**
     * 一级审批时间
     */
    @Column(name = "FIRST_APPROVAL_DATE")
    private LocalDateTime firstApprovalDate;

    /**
     * 一级审批状态：1-未审批，2-同意，3-拒绝
     */
    @Column(name = "FIRST_APPROVAL_STATUS")
    private Long firstApprovalStatus;

    /**
     * 一级审批备注
     */
    @Column(name = "FIRST_APPROVAL_REMARK")
    private String firstApprovalRemark;

    /**
     * 二级审批用户ID
     */
    @Column(name = "SECOND_APPROVAL_ID")
    private Long secondApprovalId;

    /**
     * 二级审批时间
     */
    @Column(name = "SECOND_APPROVAL_DATE")
    private LocalDateTime secondApprovalDate;

    /**
     * 二级审批状态：1-未审批，2-同意，3-拒绝
     */
    @Column(name = "SECOND_APPROVAL_STATUS")
    private Long secondApprovalStatus;

    /**
     * 二级审批备注
     */
    @Column(name = "SECOND_APPROVAL_REMARK")
    private String secondApprovalRemark;

    private static final long serialVersionUID = 1L;

}