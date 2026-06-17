package com.chinaunicom.ams.model;

import com.chinaunicom.ams.entity.CustomerInfo;
import lombok.Data;

@Data
public class CustomerModel extends CustomerInfo {
    private Long rowNum;
    private Long onGuardCount;//在岗人数
    private String groupName;
    private Long currentGroupId;
}
