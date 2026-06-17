package com.chinaunicom.ams.thirdpary.baidu.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @description: 人脸比对DTO
 * @date: 2021-03-31 15:43
 * @author: Caozhitong
 * @copyright: 2021, All Rights Reserved.
 */
@Data
public class FaceMatchDto implements Serializable {
    @JsonProperty(value = "score")
    private Float score;
    @JsonProperty(value = "face_list")
    private List<FaceMatchFace> face_list;

}
