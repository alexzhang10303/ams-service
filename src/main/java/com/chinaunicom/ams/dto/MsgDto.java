package com.chinaunicom.ams.dto;

import com.chinaunicom.ams.common.page.PageDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 推送信息
 *
 * @author: Alexzhang
 * @sice: Created by 2021-4-2 下午 11:06
 * @version: 1.0.0
 */

@Data
@ApiModel("推送信息")
public class MsgDto extends PageDto {
    @ApiModelProperty(value = " id 类型Long")
    private Long id;

    @ApiModelProperty(value = " 用户ID 类型Long")
    private Long userId;

    @ApiModelProperty(value = " 消息类型：1-其他，2-考勤确认，3-排班确认 类型Long")
    private Long msgType;

    @ApiModelProperty(value = " 信息标题 类型String")
    private String title;

    @ApiModelProperty(value = " 信息内容 类型String")
    private String text;

    @ApiModelProperty(value = " 创建时间 类型LocalDateTime")
    private String createDate;

    @ApiModelProperty(value = " 创建用户ID 类型Long")
    private Long createUserId;

}
