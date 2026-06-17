package com.chinaunicom.ams.dto;

import com.chinaunicom.ams.common.page.PageDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("驻点信息")
public class CustomerDto extends PageDto {

    @ApiModelProperty(value = " id 类型Long")
    private Long id;

    @ApiModelProperty(value = " 所属机构ID 类型Long")
    private Long groupId;

    @ApiModelProperty(value = " 驻点名称 类型String")
    private String customerName;

    @ApiModelProperty(value = " 经度 类型String")
    private String longitude;

    @ApiModelProperty(value = " 纬度 类型String")
    private String latitude;

    @ApiModelProperty(value = " 备注 类型String")
    private String remark;


    @ApiModelProperty(value = " 关键字 类型String")
    private String query;

    @ApiModelProperty(value = " 行政区划区域 类型String")
    private String region;
}
