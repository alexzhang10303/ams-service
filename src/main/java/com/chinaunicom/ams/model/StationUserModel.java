package com.chinaunicom.ams.model;

import lombok.Data;

/**
 * 在岗人员信息
 *
 * @author: Alexzhang
 * @sice: Created by 2021-05-07 下午 2:50
 * @version: 1.0.0
 */
@Data
public class StationUserModel {
    private Long stationId;
    private String hrNo;
    private String name;
    private Long userId;
    private Long teamId;
    private Long attendanceId;
}
