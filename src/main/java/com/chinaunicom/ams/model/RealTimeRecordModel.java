package com.chinaunicom.ams.model;

import com.chinaunicom.ams.entity.RealTimeRecordInfo;
import lombok.Data;

@Data
public class RealTimeRecordModel extends RealTimeRecordInfo {
    private Long rowNum;
}
