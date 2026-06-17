package com.chinaunicom.ams.dto;

import com.chinaunicom.ams.common.page.PageDto;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class RealTimeRecordInfoDto extends PageDto {
    @ApiModelProperty(value = " id 类型Long")
    private Long id;


    @ApiModelProperty(value = " 用户ID 类型Long")
    private Long userId;

    @ApiModelProperty(value = " 当前班次ID 类型Long")
    private Long localRecordId;

    @ApiModelProperty(value = " 打卡经度 类型BigDecimal")
    private BigDecimal longitude;

    @ApiModelProperty(value = " 打卡纬度 类型BigDecimal")
    private BigDecimal latitude;

    @ApiModelProperty(value = " 设备编号 类型String")
    private String deviceNo;

    @ApiModelProperty(value = " 与打卡岗位的直线距离 类型Long")
    private Long distance;

    @ApiModelProperty(value = " 速度 类型BigDecimal")
    private BigDecimal speed;
}
