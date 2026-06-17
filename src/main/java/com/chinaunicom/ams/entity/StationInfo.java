package com.chinaunicom.ams.entity;

import com.chinaunicom.ams.common.page.PageModel;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import javax.persistence.*;
@Data
@Table(name = "TB_STATION_INFO")
public class StationInfo extends PageModel implements Serializable {
    /**
     * 主键ID
     */
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 岗位名称
     */
    @Column(name = "STATION_NAME")
    private String stationName;

    /**
     * 所属驻点ID
     */
    @Column(name = "CUSTOMER_ID")
    private Long customerId;

    /**
     * 备注
     */
    @Column(name = "REMARK")
    private String remark;

    /**
     * 经度
     */
    @Column(name = "LONGITUDE")
    private BigDecimal longitude;

    /**
     * 纬度
     */
    @Column(name = "LATITUDE")
    private BigDecimal latitude;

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

    private static final long serialVersionUID = 1L;

}