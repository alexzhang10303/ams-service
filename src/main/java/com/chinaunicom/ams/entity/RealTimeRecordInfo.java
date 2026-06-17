package com.chinaunicom.ams.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import javax.persistence.*;
@Data
@Table(name = "tb_real_time_record_info")
public class RealTimeRecordInfo implements Serializable {
    /**
     * 主键ID
     */
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 创建时间
     */
    @Column(name = "CREATE_DATE")
    private LocalDateTime createDate;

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
     * 距离
     */
    @Column(name = "DISTANCE")
    private Long distance;

    /**
     * 设备编号
     */
    @Column(name = "DEVICE_NO")
    private String deviceNo;

    /**
     * 速度
     */
    @Column(name = "SPEED")
    private BigDecimal speed;

    private static final long serialVersionUID = 1L;
}