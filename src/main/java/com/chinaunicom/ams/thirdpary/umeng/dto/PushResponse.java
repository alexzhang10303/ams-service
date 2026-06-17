package com.chinaunicom.ams.thirdpary.umeng.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @description: 推送应答
 * @date: 2021-05-19 22:23
 * @author: Caozhitong
 * @copyright: 2021, All Rights Reserved.
 */
@Data
public class PushResponse implements Serializable {

    private String ret;
    private ResponseData data;

    @Data
    public static class ResponseData implements Serializable {
        private String error_code;
        private String error_msg;
        private String msg_id;
    }

}
