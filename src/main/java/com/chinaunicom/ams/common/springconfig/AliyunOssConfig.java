package com.chinaunicom.ams.common.springconfig;

import com.aliyun.oss.OSSClient;
import com.aliyun.oss.OSSClientBuilder;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

/**
 * @description: 百度人脸识别配置
 * @date: 2021-03-31 14:42
 * @author: Caozhitong
 * @copyright: 2021, All Rights Reserved.
 */
@Data
@Component
@PropertySource(value = "classpath:properties/${spring.profiles.active}/aliyun-oss-config.properties")
@ConfigurationProperties(prefix = "aliyun.oss")
public class AliyunOssConfig {

    private String accessId;

    private String accessKey;

    private String mnsEndpoint;

    private String faceBucket;


    @Bean
    public OSSClient ossClient() {
        OSSClient ossClient = (OSSClient) new OSSClientBuilder().build(mnsEndpoint, accessId, accessKey);
        return ossClient;
    }

}
