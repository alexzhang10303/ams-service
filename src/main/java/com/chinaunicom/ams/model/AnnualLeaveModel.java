package com.chinaunicom.ams.model;

import com.chinaunicom.ams.entity.AnnualLeaveInfo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class AnnualLeaveModel extends AnnualLeaveInfo {
    private Long rowNum;

    private String hrNo;

    private String userName;

    private Long groupId;

    private String hrLevel;

    private String groupName;

    private String idCard;
}
