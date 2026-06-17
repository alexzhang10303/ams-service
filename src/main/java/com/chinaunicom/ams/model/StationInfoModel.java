package com.chinaunicom.ams.model;

import com.chinaunicom.ams.entity.StationInfo;
import lombok.Data;

import java.util.List;

@Data
public class StationInfoModel extends StationInfo {
    private Long rowNum;
    private Long onGuardCount;//在岗人数
    private String customerName;
    private Long groupId;
    private List<StationUserModel> userList;//在岗人员列表
}
