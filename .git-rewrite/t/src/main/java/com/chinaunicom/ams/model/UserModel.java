package com.chinaunicom.ams.model;


import com.chinaunicom.ams.entity.UserInfo;
import lombok.Data;

/**
 * 用户Model
 *
 * @author: Caozhitong
 * @sice: Created by 2020-10-12 下午 2:50
 * @version: 1.0.0
 */
@Data
public class UserModel extends UserInfo {

    private Long rowNum;
    private String createdName;
    private String hrNo;
    private String userName;
    private Long groupId;
    private String groupName;
    private String statusDesc;
    private String hrLevel;
    private String idCard;
    private Long status;
}
