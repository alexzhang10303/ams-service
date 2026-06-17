package com.chinaunicom.ams.dto;

import com.chinaunicom.ams.common.page.PageDto;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ChangeRecordInfoDto extends PageDto {
    @ApiModelProperty(value = " id 类型Long")
    private Long id;

    @ApiModelProperty(value = " 请假单ID 类型Long")
    private Long leaveRecordId;

    @ApiModelProperty(value = " 请假排班ID 类型Long")
    private Long attendanceId;

    @ApiModelProperty(value = " 替换用户ID 类型Long")
    private Long replaceUserId;

    @ApiModelProperty(value = " 替换工时 类型Long")
    private Long hours;

    @ApiModelProperty(value = " 创建时间 类型LocalDateTime")
    private LocalDateTime createDate;

    @ApiModelProperty(value = " 状态：1-未生效，2-已生效 类型Long")
    private Long status;
}
