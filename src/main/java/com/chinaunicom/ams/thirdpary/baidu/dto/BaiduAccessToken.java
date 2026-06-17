package com.chinaunicom.ams.thirdpary.baidu.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.Instant;

/**
 * @description: AccessToken
 * @date: 2021-03-31 15:11
 * @author: Caozhitong
 * @copyright: 2021, All Rights Reserved.
 */
@Data
public class BaiduAccessToken implements Serializable {

    @JsonProperty(value = "access_token")
    private String accessToken;

    @JsonProperty(value = "expires_in")
    private Long expiresIn;

    @JsonProperty(value = "error")
    private String error;

    @JsonProperty(value = "errorDescription")
    private String error_description;

    /**
     * 百度调用的AccessToken
     */
    private volatile String cached_accessToken = "";
    /**
     * 失效期至
     */
    private volatile Instant expired = Instant.now();
}
