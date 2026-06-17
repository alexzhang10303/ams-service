package com.chinaunicom.ams.model;

import com.chinaunicom.ams.entity.TeamInfo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class TeamInfoModel extends TeamInfo {
    private Long rowNum;

    private String teamDateStr;

    private String startTimeStr;
    
    private String endTimeStr;

    private String customerName;

    private Long customerId;

    private Long stationId;

    private String stationName;

    private Long teamId;

    private Long groupId;

    private String groupName;

    private Long currentGroupId;
}
