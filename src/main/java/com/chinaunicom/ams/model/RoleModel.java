package com.chinaunicom.ams.model;

import com.chinaunicom.ams.entity.Role;
import lombok.Data;
import org.apache.xmlbeans.UserType;

/**
 * @description: 用户类型Model
 * @date: 012 2020-11-12 下午 11:52
 * @copyright: Caozhitong 2020, All Rights Reserved.
 */
@Data
public class RoleModel extends Role {
    private String optionName;
}
