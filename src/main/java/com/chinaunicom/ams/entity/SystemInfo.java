package com.chinaunicom.ams.entity;

import lombok.Data;

import java.io.Serializable;
import javax.persistence.*;
@Data
@Table(name = "tb_system_info")
public class SystemInfo implements Serializable {
    /**
     * 主键ID
     */
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 打卡半径（米）
     */
    @Column(name = "RADIUS")
    private Long radius;

    /**
     * 可打卡时间（分）
     */
    @Column(name = "DUTY_LEAD_TIME_MINUTE")
    private Long dutyLeadTimeMinute;

    /**
     * 岗位有效距离（米）
     */
    @Column(name = "EFFECTIVE_RADIUS")
    private Long effectiveRadius;

    /**
     * 实时上传定位间隔（分）
     */
    @Column(name = "UPLOAD_STEP_MINUTE")
    private Long uploadStepMinute;

    /**
     * 普通打卡考勤时是否需要活体检测，0-不需要，1-需要
     */
    @Column(name = "NEED_LIVING")
    private Long needLiving;

    private static final long serialVersionUID = 1L;
}