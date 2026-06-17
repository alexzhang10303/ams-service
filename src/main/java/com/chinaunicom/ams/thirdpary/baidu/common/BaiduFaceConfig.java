package com.chinaunicom.ams.thirdpary.baidu.common;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

/**
 * @description: 百度人脸识别配置
 * @date: 2021-03-31 14:42
 * @author: Caozhitong
 * @copyright: 2021, All Rights Reserved.
 */
@Data
@Component
@PropertySource(value = "classpath:properties/${spring.profiles.active}/baidu-config.properties")
public class BaiduFaceConfig {

    private static final String DEFAULT_APP_ID = "23907207";
    private static final String DEFAULT_API_KEY = "G0tH8yFqFRZYtkzMjKzKjy39";
    private static final String DEFAULT_SECRET_KEY = "KV15K3iaxcRu2v49n3SWymLK4SKRFZQS";
    private static final Float DEFAULT_SCALE = 0.6f;

    @Value("${face_recognition_appId}")
    private String appId;

    @Value("${face_recognition_apiKey}")
    private String apiKey;

    @Value("${face_recognition_secretKey}")
    private String secretKey;

    @Value("${face_recognition_scale}")
    private Float scale;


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

    public String getSecretKey() {
        if (!StringUtils.hasLength(appId)) {
            return DEFAULT_SECRET_KEY;
        }
        return secretKey;
    }

    public Float getScale() {
        if (scale <= 0) {
            return DEFAULT_SCALE;
        }
        return scale;
    }
}
