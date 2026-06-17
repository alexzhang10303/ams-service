package com.chinaunicom.ams.dto;

import com.chinaunicom.ams.common.annotation.Base64ByteData;
import com.chinaunicom.ams.common.page.PageDto;
import com.chinaunicom.ams.dto.valid.ValidGroup;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.persistence.Column;


/**
 * 用户信息
 *
 * @author: Caozhitong
 * @sice: Created by 2020-10-11 下午 11:06
 * @version: 1.0.0
 */

@Data
@ApiModel("用户信息")
public class UserDto extends PageDto {

    @ApiModelProperty(value = " id 类型Long")
    private Long id;

    @ApiModelProperty(value = " 登录名 类型String")
    private String loginNo;

    @ApiModelProperty(value = " 员工编号 类型String")
    private String hrNo;

    @ApiModelProperty(value = " 密码 类型String")
    private String password;

    @ApiModelProperty(value = " 姓名 类型String")
    private String userName;

    @ApiModelProperty(value = " 身份证 类型String")
    private String idCard;

    @ApiModelProperty(value = " 电话 类型String")
    private String phone;

    @ApiModelProperty(value = " 年龄 类型Long")
    private Long age;

    @ApiModelProperty(value = " 性别 类型String")
    private String sex;

    @ApiModelProperty(value = " 职级 类型String")
    private String hrLevel;

    @ApiModelProperty(value = " 组织ID 类型Long")
    private Long groupId;

    @ApiModelProperty(value = " 状态 类型Long")
    private Long status;

    @ApiModelProperty(value = " 旧密码 类型String")
    private String oldPassword;

    @ApiModelProperty(value = " 新密码 类型String")
    private String newPassword;

    @ApiModelProperty(value = " 设备号 类型String")
    private String deviceNo;

    @ApiModelProperty(value = " OS类型 类型Long")
    private Long mobileOS;

    @ApiModelProperty(value = " 验证码 类型String")
    @JsonProperty("CAPTCHA")
    private String CAPTCHA;

    @ApiModelProperty(value = " 推送ID 类型String")
    private String msgId;

    @ApiModelProperty(value = " 照片image 类型String, BASE64，不需要包括base64头信息")
    @Base64ByteData(base64Valid = true, message = "文件字节码信息错误, 请确定是否为BASE64加密!", groups = {ValidGroup.AppUploadImage.class})
    @Base64ByteData(base64Valid = false, dataLenValid = true,
            message = "文件字节码大小超过限制!", limitSize = 9L, groups = {ValidGroup.AppUploadImage.class})
    private String image;

    @ApiModelProperty(value = " 起始日期 类型String")
    private String startDate;

    @ApiModelProperty(value = " 结束日期 类型String")
    private String endDate;

    @ApiModelProperty(value = " 查询日期 类型String")
    private String queryDate;
}
