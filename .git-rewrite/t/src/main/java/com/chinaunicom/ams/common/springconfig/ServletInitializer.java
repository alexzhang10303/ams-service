package com.chinaunicom.ams.common.springconfig;

import com.chinaunicom.ams.AmsApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.core.annotation.Order;

/**
 * 自定义的web servlet初始化类
 * 如果项目被打包为war运行在外置容器中, 必须有该文件, 否则无法初始化Servlet!!!
 */
@Order(1)
public class ServletInitializer extends SpringBootServletInitializer {

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(AmsApplication.class);
    }
}
