package com.chinaunicom.ams.entity;

import com.chinaunicom.ams.common.page.PageModel;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import javax.persistence.*;
@Data
@Table(name = "TB_TEAM_INFO")
public class TeamInfo extends PageModel implements Serializable {
    /**
     * 主键ID
     */
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 班组名称
     */
    @Column(name = "TEAM_NAME")
    private String teamName;

    /**
     * 所属岗位ID
     */
    @Column(name = "STATION_ID")
    private Long stationId;

    /**
     * 备注
     */
    @Column(name = "REMARK")
    private String remark;

    /**
     * 开始时间
     */
    @Column(name = "START_TIME")
    private LocalTime startTime;

    /**
     * 结束时间
     */
    @Column(name = "END_TIME")
    private LocalTime endTime;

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
     * 工时
     */
    @Column(name = "HOURS")
    private BigDecimal hours;

    /**
     * 是否验证打卡点位
     */
    @Column(name = "IS_CHECK")
    private Long isCheck;

    private static final long serialVersionUID = 1L;

}