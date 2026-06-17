package com.chinaunicom.ams.dto;

import com.chinaunicom.ams.common.page.PageDto;
import io.swagger.annotations.ApiModel;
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
    private Long Id;
    private String userNo = "";
    private String password = "";
    private String userName = "";
    private String idCard = "";
    private String phone= "";
    private Long age = 0L;
    private String sex= "";
    private String hrLevel= "";
    private Long groupId;
    private Long status;
    private String hrNo = "";
    private String oldPassword = "";
    private String newPassword = "";


}
