package com.chinaunicom.ams.model;

import com.chinaunicom.ams.entity.GroupInfo;
import lombok.Data;

@Data
public class GroupInfoModel extends GroupInfo {
    private Long rowNum;
    private String upperGroupName;
    private String examineUserName;
}
