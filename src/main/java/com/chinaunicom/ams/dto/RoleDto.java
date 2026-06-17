package com.chinaunicom.ams.dto;

import com.chinaunicom.ams.common.page.PageDto;
import com.chinaunicom.ams.dto.valid.ValidGroup;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @description: 用户类型Dto
 * @date: 2020-11-15 09:47
 * @copyright: Caozhitong 2020, All Rights Reserved.
 */
@Data
public class RoleDto extends PageDto {


    @ApiModelProperty(value = " id 类型Integer ", example = "0")
    @NotNull(message = "角色ID不能为空！", groups = {ValidGroup.RoleOption.class, ValidGroup.RoleEdit.class,
            ValidGroup.RoleAssignedList.class, ValidGroup.RoleRemove.class})
    private Integer id;


    @NotNull(message = "角色名称不能为空！", groups = {ValidGroup.RoleAdd.class, ValidGroup.RoleEdit.class})
    private String name;

    @Valid
//    @NotNull(message = "角色分配菜单不能为空！", groups = {ValidGroup.UserTypeAssignOption.class})
    private List<OptionDto> optionList;
}
