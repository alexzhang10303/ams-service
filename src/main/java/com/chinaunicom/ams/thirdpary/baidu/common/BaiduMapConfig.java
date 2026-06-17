package com.chinaunicom.ams.thirdpary.baidu.common;


import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

/**
 * @description: 百度地图配置
 * @date: 2021-05-22 14:42
 * @author: Alexzhang
 * @copyright: 2021, All Rights Reserved.
 */
@Data
@Component
@PropertySource(value = "classpath:properties/${spring.profiles.active}/baidu-config.properties")
public class BaiduMapConfig {

    private static final String DEFAULT_APP_ID = "24178329";
    private static final String DEFAULT_API_KEY = "32q2Ysh5ZNUrXgm9XTQ8f043yQNB7GVV";
    //private static final String DEFAULT_SECRET_KEY = "KV15K3iaxcRu2v49n3SWymLK4SKRFZQS";

    @Value("${map_recognition_appId}")
    private String appId;

    @Value("${map_recognition_apiKey}")
    private String apiKey;


    public String getAppId() {
        if (!StringUtils.hasLength(appId)) {
            return DEFAULT_APP_ID;
        }
        return appId;
    }

    public String getApiKey() {
        if (!StringUtils.hasLength(appId)) {
            return DEFAULT_API_KEY;
        }
        return apiKey;
    }

}
