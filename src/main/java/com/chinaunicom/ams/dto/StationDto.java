package com.chinaunicom.ams.dto;

import com.chinaunicom.ams.common.page.PageDto;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("岗位信息")
public class StationDto extends PageDto {
    @ApiModelProperty(value = " id 类型Long")
    private Long id;

    @ApiModelProperty(value = " 所属驻点ID 类型Long")
    private Long customerId;

    @ApiModelProperty(value = " 岗位名称 类型String")
    private String stationName;

    @ApiModelProperty(value = " 经度 类型String")
    private String longitude;

    @ApiModelProperty(value = " 纬度 类型String")
    private String latitude;

    @ApiModelProperty(value = " 备注 类型String")
    private String remark;
}
