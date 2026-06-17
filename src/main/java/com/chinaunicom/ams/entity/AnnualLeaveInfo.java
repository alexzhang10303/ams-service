package com.chinaunicom.ams.entity;

import com.chinaunicom.ams.common.page.PageModel;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import javax.persistence.*;
@Data
@Table(name = "tb_annual_leave_info")
public class AnnualLeaveInfo extends PageModel implements Serializable {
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
     * 年份
     */
    @Column(name = "YEAR")
    private String year;

    /**
     * 总年假数(小时)
     */
    @Column(name = "ANNUAL_LEAVE")
    private BigDecimal annualLeave;

    /**
     * 已请年假(小时)
     */
    @Column(name = "USED_COUNT")
    private BigDecimal usedCount;

    /**
     * 创建时间
     */
    @Column(name = "CREATE_DATE")
    private LocalDateTime createDate;

    /**
     * 状态：1-可用，2-作废
     */
    @Column(name = "STATUS")
    private Long status;

    /**
     * 截止时间
     */
    @Column(name = "EXPIRING_DATE")
    private LocalDate expiringDate;

    private static final long serialVersionUID = 1L;

}