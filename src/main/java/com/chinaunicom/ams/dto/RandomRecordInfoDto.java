package com.chinaunicom.ams.dto;

import com.chinaunicom.ams.common.annotation.Base64ByteData;
import com.chinaunicom.ams.common.page.PageDto;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class RandomRecordInfoDto extends PageDto {
    @ApiModelProperty(value = " id 类型Long")
    private Long id;

    @ApiModelProperty(value = " 用户ID 类型Long")
    private Long userId;

    @ApiModelProperty(value = " 当前班次ID 类型Long")
    private Long localRecordId;

    @ApiModelProperty(value = " 抽查时间 类型LocalDateTime")
    private LocalDateTime recordTime;

    @ApiModelProperty(value = " 打卡允许延时 类型Long")
    private Long minuteStep;

    @ApiModelProperty(value = " 打卡时间 类型LocalDateTime")
    private LocalDateTime checkTime;

    @ApiModelProperty(value = " 打卡经度 类型BigDecimal")
    private BigDecimal longitude;

    @ApiModelProperty(value = " 打卡纬度 类型BigDecimal")
    private BigDecimal latitude;

    @ApiModelProperty(value = " 考勤状态：1-未打卡，2-正常，3-异常 类型Long")
    private Long status;

    @ApiModelProperty(value = " 抽查时间 类型String")
    private String recordTimeStr;

    @ApiModelProperty(value = " 打卡距离 类型Long")
    private Long distance;

    @ApiModelProperty(value = " 照片image 类型String, BASE64，不需要包括base64头信息")
    @Base64ByteData(base64Valid = true, message = "文件字节码信息错误, 请确定是否为BASE64加密!")
    @Base64ByteData(base64Valid = false, dataLenValid = true,
            message = "文件字节码大小超过限制!", limitSize = 9L)
    private String image;

    @ApiModelProperty(value = " 组织ID 类型String")
    private Long groupId;
}
