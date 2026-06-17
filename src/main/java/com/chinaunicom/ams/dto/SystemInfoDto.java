package com.chinaunicom.ams.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("系统信息")
public class SystemInfoDto {

    @ApiModelProperty(value = " 打卡半径（米） 类型Long")
    private Long radius;

    @ApiModelProperty(value = " 可打卡时间（分） 类型Long")
    private Long dutyLeadTimeMinute;

    @ApiModelProperty(value = " 岗位有效距离（米） 类型Long")
    private Long effectiveRadius;

    @ApiModelProperty(value = " 实时上传定位间隔（分） 类型Long")
    private Long uploadStepMinute;

    @ApiModelProperty(value = " 普通打卡考勤时是否需要活体检测 类型Long")
    private Long needLiving;
}
