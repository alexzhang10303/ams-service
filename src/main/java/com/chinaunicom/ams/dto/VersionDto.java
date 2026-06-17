package com.chinaunicom.ams.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.persistence.Column;
import java.time.LocalDateTime;

/**
 * 版本信息
 *
 * @author: Alexzhang
 * @sice: Created by 2021-06-17 下午 11:06
 * @version: 1.0.0
 */

@Data
@ApiModel("版本信息")
public class VersionDto {

    @ApiModelProperty(value = " id 类型Long")
    private Long id;

    @ApiModelProperty(value = " 发布号 类型String")
    private Long releaseId;

    @ApiModelProperty(value = " 版本号 类型String")
    private String version;

    @ApiModelProperty(value = " 系统os 类型String")
    private Long mobileOS;

    @ApiModelProperty(value = " 升级路径url 类型String")
    private String url;

    @ApiModelProperty(value = " 创建时间 类型Date")
    private LocalDateTime createDate;

    @ApiModelProperty(value = " 是否强制升级 类型Long 1-非强制，2-强制")
    private Long isCompelUpdate;

}
