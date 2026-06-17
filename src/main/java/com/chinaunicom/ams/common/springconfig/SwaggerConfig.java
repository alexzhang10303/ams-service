
package com.chinaunicom.ams.common.springconfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

import java.util.HashSet;
import java.util.Set;

/**
 * Swagger配置
 *
 * @author: Caozhitong
 * @sice: Created by 2020-03-06 上午 9:52
 * @version: 1.0.0
 */
@Configuration
@EnableSwagger2
public class SwaggerConfig {
    @Bean
    public Docket api() {

        Set<String> produces = new HashSet<String>();
        produces.add("application/json");

        return new Docket(DocumentationType.SWAGGER_2)
                .apiInfo(apiInfo())
                .useDefaultResponseMessages(false)
                .produces(produces)
                .select()
                // 按照包名定义
                .apis(RequestHandlerSelectors.basePackage("com.chinaunicom.ams.controller"))
                //.paths(PathSelectors.regex("/API/.*"))
                .paths(PathSelectors.any())
                .build();
    }

    private ApiInfo apiInfo() {
        ApiInfo apiInfo = new ApiInfo("AMS-Service API",
                "AMS-Service Java API",
                "0.0.1",
                "ChinaUnicom",
                "ChinaUnicom",
                "Copyright ©1999-2021 ChinaUnicom All Rights Reserved.中国联合网络通信集团有限公司",
                "http://www.chinaunicom.com.cn/"
        );
        return apiInfo;
    }
}
