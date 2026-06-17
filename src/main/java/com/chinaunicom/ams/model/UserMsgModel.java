package com.chinaunicom.ams.model;

import com.chinaunicom.ams.entity.UserMsgInfo;
import lombok.Data;
/**
 * 用户推送信息
 *
 * @author: Alexzhang
 * @sice: Created by 2021-4-05 下午 2:50
 * @version: 1.0.0
 */
@Data
public class UserMsgModel extends UserMsgInfo {
    private String msgTypeDesc;
    private String name;
    private String statusDesc;

    private Long osType;
    private String deviceNo;
    private String msgId;
}
