package com.chinaunicom.ams.thirdpary.baidu.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

/**
 * @description: 地图检索DTO
 * @date: 2021-05-22 15:43
 * @author: Alexzhang
 * @copyright: 2021, All Rights Reserved.
 */
@Data
public class MapSearchDto {

    @JsonProperty(value = "result_type")
    private String result_type;

    @JsonProperty(value = "results")
    private List<MapPoiInfo> poi_list;
}
