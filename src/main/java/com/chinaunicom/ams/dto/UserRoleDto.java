package com.chinaunicom.ams.dto;

import com.chinaunicom.ams.dto.valid.ValidGroup;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @description: 用户角色
 * @date: 2021-05-30 15:48
 * @author: Caozhitong
 * @copyright: 2021, All Rights Reserved.
 */
@Data
public class UserRoleDto {

    @ApiModelProperty(value = " userId 类型Integer ", example = "0")
    @NotNull(message = "用户ID不能为空！", groups = {ValidGroup.UserRoleRelation.class})
    private Integer userId;

    @Valid
    private List<UserRoleRoleIds> roleIds;

    @Data
    public static class UserRoleRoleIds {
        @ApiModelProperty(value = " roleId 类型Integer ", example = "0")
        @NotNull(message = "角色ID不能为空！", groups = {ValidGroup.UserRoleRelation.class})
        private Integer roleId;

    }

}
