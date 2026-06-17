package com.chinaunicom.ams.model;

import com.chinaunicom.ams.entity.ChangeRecordInfo;
import lombok.Data;

@Data
public class ChangeRecordModel extends ChangeRecordInfo {
    private Long rowNum;
}
