package com.chinaunicom.ams.thirdpary.baidu.compose;


import com.chinaunicom.ams.common.component.HttpWebClient;
import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.common.util.JsonUtil;
import com.chinaunicom.ams.thirdpary.baidu.common.BaiduApi;
import com.chinaunicom.ams.thirdpary.baidu.common.BaiduConstant;
import com.chinaunicom.ams.thirdpary.baidu.common.BaiduMapConfig;
import com.chinaunicom.ams.thirdpary.baidu.dto.FaceMatchDto;
import com.chinaunicom.ams.thirdpary.baidu.dto.MapSearchDto;
import lombok.extern.slf4j.Slf4j;
import org.apache.tomcat.util.codec.binary.Base64;
import org.springframework.boot.configurationprocessor.json.JSONObject;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @description: 百度地图
 * @date: 2021-05-22 15:00
 * @author: Alexzhang
 * @copyright: 2021, All Rights Reserved.
 */
@Slf4j
@Component
public class BaiduMapCompose {

    @Resource
    private JsonUtil jsonUtil;
    @Resource
    private HttpWebClient httpWebClient;
    @Resource
    private BaiduMapConfig baiduMapConfig;



    /**
     * 地点检索
     *
     * @param query
     * @param region
     * @return
     */
    public ComResult<MapSearchDto> mapSearch(String query, String region) {
        ComResult result = ComResult.success();

        try {
            log.info("进行地图搜索, 关键字{} & 行政区划{} !", query, region);
            String requestUrl = BaiduApi.getMapV2MatchUrl(baiduMapConfig.getApiKey(),query,region);
            String resultContent = httpWebClient.get(requestUrl, String.class, 25L);
            //log.info("搜索应答结果{}", resultContent);

            JSONObject resultJson = new JSONObject(resultContent);
            if (!"0".equals(resultJson.get(BaiduConstant.MAP_STATUS).toString())) {
                result.setSuccess(false);
                result.setMessage("System error, " + resultJson.get(BaiduConstant.MAP_MSG).toString());
            } else {
                result.setData(jsonUtil.convertJsonToBean(resultJson.toString(), MapSearchDto.class));
            }
        } catch (Exception e) {
            log.error("地图搜索错误:{}", e.getMessage());
            result.setSuccess(false);
            result.setMessage("地图搜索错误：" + e.getMessage());
        }
        log.info("进行地图搜索结果：{}", result.toString());
        return result;
    }
}
