package com.chinaunicom.ams.model;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author: Alex Zhang
 * @sice: Created by 2021/9/13 09:48
 * @version: 1.0.0
 */
@Data
public class BigScreenCustomerModel {

    private Long customerId;

    private String customerName;

    private Long stationId;

    private String stationName;

    private Long stationCount;

    private BigDecimal longitude;

    private BigDecimal latitude;

    private BigDecimal customerLongitude;

    private BigDecimal customerLatitude;

}
