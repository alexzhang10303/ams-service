package com.chinaunicom.ams.common.springconfig;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

/**
 * @author Caozhitong
 * @description: other-nogroup.properties属性文件
 * @date: 022 2020 10 22 下午 10:00
 */
@Data
@Component
@PropertySource(value = "classpath:properties/${spring.profiles.active}/other-nogroup.properties")
public class OtherNoGroupConfiguration {

    @Value("${system.temp.dir}")
    private String systemTmpDir;

    @Value("${realData}")
    private String realData;
}
