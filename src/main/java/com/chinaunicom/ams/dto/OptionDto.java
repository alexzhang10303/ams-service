package com.chinaunicom.ams.dto;

import com.chinaunicom.ams.common.page.PageDto;
import com.chinaunicom.ams.dto.valid.ValidGroup;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @description: 菜单Dto
 * @date: 012 2020-11-12 下午 08:47
 * @copyright: Caozhitong 2020, All Rights Reserved.
 */
@Data
@ApiModel("菜单Dto")
public class OptionDto extends PageDto {

    private static final long serialVersionUID = 2723839427123190094L;

    @ApiModelProperty(value = " 菜单id 类型Long ", example = "0")
    @NotNull(message = "菜单ID不能为空！", groups = {ValidGroup.OptionEdit.class, ValidGroup.RoleOption.class})
    private Integer id;

    @ApiModelProperty(value = " 层级 类型Long ", example = "0")
    @NotNull(message = "层级不能为空！", groups = {ValidGroup.OptionEdit.class, ValidGroup.OptionAdd.class})
    private Integer levelStep;

    @ApiModelProperty(value = " 名称 类型String ", example = "0")
    @NotNull(message = "名称不能为空！", groups = {ValidGroup.OptionEdit.class, ValidGroup.OptionAdd.class})
    private String detail;

    @ApiModelProperty(value = " url 类型String ", example = "0")
    @NotNull(message = "url不能为空！", groups = {ValidGroup.OptionEdit.class, ValidGroup.OptionAdd.class})
    private String url;

    @ApiModelProperty(value = " 上级ID 类型String ", example = "0")
    private Integer parentLevelId;

    @ApiModelProperty(value = " 是否隐藏 类型String ", example = "0")
    private boolean hide;

    @ApiModelProperty(value = " 图标名称 类型String ", example = "0")
    private String icon;

    @ApiModelProperty(value = " 映射文件路径 类型String ", example = "0")
    @NotNull(message = "映射文件路径不能为空！", groups = {ValidGroup.OptionEdit.class, ValidGroup.OptionAdd.class})
    private String component;

    @ApiModelProperty(value = " 代码 类型String ", example = "0")
    private String code;
}
