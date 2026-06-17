package com.chinaunicom.ams.thirdpary.baidu.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * @description: 地图点位Location信息
 * @date: 2021-05-22 15:03
 * @author: Alexzhang
 * @copyright: 2021, All Rights Reserved.
 */
@Data
public class PoiLocation {

    @JsonProperty(value = "lat")
    private String lat;

    @JsonProperty(value = "lng")
    private String lng;
}
