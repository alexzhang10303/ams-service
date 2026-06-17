package com.chinaunicom.ams.dto;

import com.chinaunicom.ams.common.page.PageDto;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class AnnualLeaveInfoDto extends PageDto {
    @ApiModelProperty(value = " id 类型Long")
    private Long id;

    @ApiModelProperty(value = " 用户ID 类型Long")
    private Long userId;

    @ApiModelProperty(value = " 年份 类型String")
    private String year;

    @ApiModelProperty(value = " 总年假数 类型Long")
    private String annualLeave;

    @ApiModelProperty(value = " 已请年假 类型Long")
    private String usedCount;

    @ApiModelProperty(value = " 状态：1-可用，2-作废 类型Long")
    private Long status;

    @ApiModelProperty(value = " 有效期 类型String")
    private String expiringDate;

    @ApiModelProperty(value = " 员工编号 类型Long")
    private String hrNo;

    @ApiModelProperty(value = " 用户姓名 类型Long")
    private String userName;

    @ApiModelProperty(value = " 组织ID 类型Long")
    private Long groupId;
}
