package com.chinaunicom.ams.entity;

import com.chinaunicom.ams.common.page.PageModel;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import javax.persistence.*;
@Data
@Table(name = "TB_CUSTOMER_INFO")
public class CustomerInfo extends PageModel implements Serializable {
    /**
     * 主键ID
     */
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 驻点名称
     */
    @Column(name = "CUSTOMER_NAME")
    private String customerName;

    /**
     * 所属单位ID
     */
    @Column(name = "GROUP_ID")
    private Long groupId;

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