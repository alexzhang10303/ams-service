package com.chinaunicom.ams.thirdpary.baidu.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * @description: 地图点位信息
 * @date: 2021-05-22 15:03
 * @author: Alexzhang
 * @copyright: 2021, All Rights Reserved.
 */
@Data
public class MapPoiInfo {
    @JsonProperty(value = "name")
    private String name;

    @JsonProperty(value = "location")
    private PoiLocation location;

    @JsonProperty(value = "address")
    private String address;

    @JsonProperty(value = "province")
    private String province;

    @JsonProperty(value = "city")
    private String city;

    @JsonProperty(value = "area")
    private String area;

    @JsonProperty(value = "street_id")
    private String street_id;

    @JsonProperty(value = "detail")
    private String detail;

    @JsonProperty(value = "uid")
    private String uid;
}
