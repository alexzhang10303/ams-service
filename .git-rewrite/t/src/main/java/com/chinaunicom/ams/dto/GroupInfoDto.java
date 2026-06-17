package com.chinaunicom.ams.dto;

import com.chinaunicom.ams.common.page.PageDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("组织信息")
public class GroupInfoDto extends PageDto {
    @ApiModelProperty(value = " id 类型Integer")
    private Integer id;

    @ApiModelProperty(value = " 组织名称 类型String 长度 50")
    private String groupName = "";

    @ApiModelProperty(value = " 组织层级 类型String 长度 50")
    private String groupLevel = "";

    @ApiModelProperty(value = " 上级机构ID 类型Integer")
    private Integer upperGroupId;

    @ApiModelProperty(value = " 是否审批节点 类型Integer ")
    private Integer isNeedExamine;

    @ApiModelProperty(value = " 审批人ID 类型Integer ")
    private Integer examineUserId;

}
