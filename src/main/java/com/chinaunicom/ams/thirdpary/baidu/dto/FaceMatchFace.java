package com.chinaunicom.ams.thirdpary.baidu.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @description:
 * @date: 2021-05-19 09:03
 * @author: Caozhitong
 * @copyright: 2021, All Rights Reserved.
 */
@Data
public class FaceMatchFace implements Serializable {
    @JsonProperty(value = "face_token")
    private String face_token;
}
