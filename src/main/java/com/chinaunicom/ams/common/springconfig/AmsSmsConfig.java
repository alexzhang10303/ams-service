package com.chinaunicom.ams.common.springconfig;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

/**
 * @description: 短信配置服务
 * @date: 2021-04-13 13:14
 * @author: Caozhitong
 * @copyright: 2021, All Rights Reserved.
 */
@Data
@Component
@PropertySource(value = "classpath:properties/${spring.profiles.active}/sms-config.properties")
public class AmsSmsConfig {

    @Value("${ams.sms.provider}")
    private String smsProvider;

    // ################################ 百度的配置，暂时未启用

    // ################################ 阿里云的配置
    @Value("${aliyun.sms.code.template}")
    private String aliyunCodeTemplate;

    @Value("${aliyun.sms.sign.id}")
    private String aliyunSmsSign;

    @Value("${aliyun.sms.accessKeyId}")
    private String aliyunAccessKeyId;

    @Value("${aliyun.sms.accessKeySecret}")
    private String aliyunAccessKeySecret;
}
