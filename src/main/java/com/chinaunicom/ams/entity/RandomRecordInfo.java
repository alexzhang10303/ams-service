package com.chinaunicom.ams.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import javax.persistence.*;
@Data
@Table(name = "tb_random_record_info")
public class RandomRecordInfo implements Serializable {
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
     * 当前班次ID
     */
    @Column(name = "LOCAL_RECORD_ID")
    private Long localRecordId;

    /**
     * 抽查时间
     */
    @Column(name = "RECORD_TIME")
    private LocalDateTime recordTime;

    /**
     * 打卡允许延时
     */
    @Column(name = "MINUTE_STEP")
    private Long minuteStep;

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
     * 打卡时间
     */
    @Column(name = "CHECK_TIME")
    private LocalDateTime checkTime;

    /**
     * 打卡经度
     */
    @Column(name = "LONGITUDE")
    private BigDecimal longitude;

    /**
     * 打卡纬度
     */
    @Column(name = "LATITUDE")
    private BigDecimal latitude;

    /**
     * 打卡距离
     */
    @Column(name = "DISTANCE")
    private Long distance;

    /**
     * 考勤状态：1-未打卡，2-正常，3-异常
     */
    @Column(name = "STATUS")
    private Long status;

    private static final long serialVersionUID = 1L;


}