package com.chinaunicom.ams.controller;

import io.swagger.annotations.Api;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@Api(value = "IndexController", tags = "系统欢迎Controller")
public class IndexController implements ErrorController {


    /**
     * 配置url通配符，拦截多个地址
     *
     * @return
     */
    @GetMapping(value = {
            "/"
    })
    public String index() {
        return "index";
    }

    @Override
    public String getErrorPath() {
        return "/error";
    }

    @GetMapping(value = "/error")
    public String error() {
        //返回index页面
        return "index";
    }

}
