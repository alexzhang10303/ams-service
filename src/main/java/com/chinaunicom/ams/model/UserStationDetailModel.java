package com.chinaunicom.ams.model;

import lombok.Data;

/**
 * 个人履历信息
 *
 * @author: Alexzhang
 * @sice: Created by 2021-05-07 下午 2:50
 * @version: 1.0.0
 */
@Data
public class UserStationDetailModel {
    private Long rowNum;
    private Long id;
    private String name;
    private Long customerId;
    private String customerName;
    private Long stationId;
    private String stationName;
    private Long dutyCount;
    private Long errorCount;
    private Long leaveCount;
}
