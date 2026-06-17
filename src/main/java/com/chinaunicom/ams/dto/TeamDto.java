package com.chinaunicom.ams.dto;

import com.chinaunicom.ams.common.page.PageDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.persistence.Column;
import java.sql.Time;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@ApiModel("班组信息")
public class TeamDto extends PageDto {
    @ApiModelProperty(value = " id 类型Long")
    private Long id;

    @ApiModelProperty(value = " 所属岗位ID 类型Long")
    private Long stationId;

    @ApiModelProperty(value = " 班组名称 类型String")
    private String teamName;

    @ApiModelProperty(value = " 开始时间")
    private LocalTime startTime;

    @ApiModelProperty(value = " 结束时间")
    private LocalTime endTime;

    @ApiModelProperty(value = " 备注 类型String")
    private String remark;

    @ApiModelProperty(value = " 排班日期 类型String")
    private String teamDateStr;

    @ApiModelProperty(value = " 开始时间")
    private String startTimeStr;

    @ApiModelProperty(value = " 结束时间")
    private String endTimeStr;

    @ApiModelProperty(value = " 工时")
    private String hours;

    @ApiModelProperty(value = " 所属驻点ID 类型Long")
    private Long customerId;

    @ApiModelProperty(value = " 所属组织ID 类型Long")
    private Long groupId;

    @ApiModelProperty(value = " 是否外勤打卡 类型Long")
    private Long isCheck;
}
