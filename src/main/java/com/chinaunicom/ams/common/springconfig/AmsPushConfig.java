package com.chinaunicom.ams.common.springconfig;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

/**
 * @description: 推送
 * @date: 2021-04-13 13:14
 * @author: Caozhitong
 * @copyright: 2021, All Rights Reserved.
 */
@Data
@Component
@PropertySource(value = "classpath:properties/${spring.profiles.active}/push-config.properties")
public class AmsPushConfig {

    // ################################ umeng的配置
    @Value("${umeng.push.android.appKey}")
    private String umengAndroidAppKey;

    @Value("${umeng.push.android.appSecret}")
    private String umengAndroidAppSecret;

    @Value("${umeng.push.ios.appKey}")
    private String umengIosAppKey;

    @Value("${umeng.push.ios.appSecret}")
    private String umengIosAppSecret;

    @Value("${push.provider}")
    private String pushProvider;


    // ################################ 极光的配置
    @Value("${jpush.appKey}")
    private String jpushAppKey;
    @Value("${jpush.masterSecret}")
    private String jpushMasterSecret;


}
