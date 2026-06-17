package com.chinaunicom.ams.entity;

import com.chinaunicom.ams.common.page.PageModel;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import javax.persistence.*;
@Data
@Table(name = "tb_attendance_record_info")
public class AttendanceRecordInfo extends PageModel implements Serializable {
    /**
     * 主键ID
     */
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 用户ID
     */
    @Column(name = "USER_ID")
    private Long userId;

    /**
     * 所属班组ID
     */
    @Column(name = "TEAM_ID")
    private Long teamId;

    /**
     * 排班日期
     */
    @Column(name = "TEAM_DATE")
    private LocalDate teamDate;

    /**
     * 工时
     */
    @Column(name = "HOURS")
    private BigDecimal hours;

    /**
     * 创建时间
     */
    @Column(name = "CREATE_DATE")
    private LocalDateTime createDate;

    /**
     * 创建人ID
     */
    @Column(name = "CREATE_USER_ID")
    private Long createUserId;

    /**
     * 上班时间
     */
    @Column(name = "ON_DUTY_TIME")
    private LocalDateTime onDutyTime;

    /**
     * 上班打卡状态：1-已打卡，2-未打卡，3-迟到
     */
    @Column(name = "ON_DUTY_STATUS")
    private Long onDutyStatus;

    /**
     * 上班打卡经度
     */
    @Column(name = "ON_DUTY_LONGITUDE")
    private BigDecimal onDutyLongitude;

    /**
     * 上班打卡纬度
     */
    @Column(name = "ON_DUTY_LATITUDE")
    private BigDecimal onDutyLatitude;

    /**
     * 下班时间
     */
    @Column(name = "OFF_DUTY_TIME")
    private LocalDateTime offDutyTime;

    /**
     * 下班打卡状态：1-已打卡，2-未打卡，3-早退
     */
    @Column(name = "OFF_DUTY_STATUS")
    private Long offDutyStatus;

    /**
     * 上班打卡经度
     */
    @Column(name = "OFF_DUTY_LONGITUDE")
    private BigDecimal offDutyLongitude;

    /**
     * 上班打卡纬度
     */
    @Column(name = "OFF_DUTY_LATITUDE")
    private BigDecimal offDutyLatitude;

    /**
     * 考勤状态：1-正常，2-异常，3-请假
     */
    @Column(name = "STATUS")
    private Long status;

    /**
     * 排班类型：1-正常，2-加班，3-调班
     */
    @Column(name = "RECORD_TYPE")
    private Long recordType;

    /**
     * 排班确认批次号
     */
    @Column(name = "TEAM_BATCH_NO")
    private String teamBatchNo;

    /**
     * 排班确认状态：1-未下发，2-已下发，3-已确认
     */
    @Column(name = "TEAM_CONFIRM_STATUS")
    private Long teamConfirmStatus;

    /**
     * 考勤确认批次号
     */
    @Column(name = "ATTENDANCE_BATCH_NO")
    private String attendanceBatchNo;

    /**
     * 考勤确认状态：1-未下发，2-已下发，3-已确认
     */
    @Column(name = "ATTENDANCE_CONFIRM_STATUS")
    private Long attendanceConfirmStatus;

    private static final long serialVersionUID = 1L;

}