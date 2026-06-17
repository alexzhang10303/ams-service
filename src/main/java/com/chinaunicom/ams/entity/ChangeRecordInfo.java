package com.chinaunicom.ams.entity;

import com.chinaunicom.ams.common.page.PageModel;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import javax.persistence.*;
@Data
@Table(name = "tb_change_record_info")
public class ChangeRecordInfo extends PageModel implements Serializable {
    /**
     * 主键ID
     */
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 请假单ID
     */
    @Column(name = "LEAVE_RECORD_ID")
    private Long leaveRecordId;

    /**
     * 请假排班ID
     */
    @Column(name = "ATTENDANCE")
    private Long attendanceId;

    /**
     * 替换用户ID
     */
    @Column(name = "REPLACE_USER_ID")
    private Long replaceUserId;

    /**
     * 替换工时
     */
    @Column(name = "HOURS")
    private BigDecimal hours;

    /**
     * 创建时间
     */
    @Column(name = "CREATE_DATE")
    private LocalDateTime createDate;

    /**
     * 状态：1-未生效，2-已生效
     */
    @Column(name = "STATUS")
    private Long status;

    private static final long serialVersionUID = 1L;


}