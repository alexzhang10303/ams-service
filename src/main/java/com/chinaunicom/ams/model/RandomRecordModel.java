package com.chinaunicom.ams.model;

import com.chinaunicom.ams.entity.RandomRecordInfo;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class RandomRecordModel extends RandomRecordInfo {
    private Long rowNum;

    private BigDecimal stationLon;

    private BigDecimal stationLat;

    private String randomStatus;

    private String stationName;

    private String groupName;

    private String hrNo;

    private String userName;
}
