package com.chinaunicom.ams.common.interceptor;

import com.chinaunicom.ams.common.annotation.JwtIgnore;
import com.chinaunicom.ams.common.constant.Constants;
import com.chinaunicom.ams.common.exception.AuthException;
import com.chinaunicom.ams.common.exception.AuthInvalidException;
import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.common.result.ResultCode;
import com.chinaunicom.ams.common.springconfig.SpringContextUtil;
import com.chinaunicom.ams.common.util.JwtTokenUtil;
import com.chinaunicom.ams.service.AppService;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.util.StringUtils;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Jwt拦截器
 *
 * @author: Caozhitong
 * @sice: Created by 2020-10-11 下午 9:46
 * @version: 1.0.0
 */
@Slf4j
public class JwtInterceptor extends HandlerInterceptorAdapter {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        //DEBUG模式直接返回true
        if (Constants.IS_DEBUG) {
            return true;
        }

        // 忽略带JwtIgnore注解的请求, 不做后续token认证校验
        if (handler instanceof HandlerMethod) {
            HandlerMethod handlerMethod = (HandlerMethod) handler;
            JwtIgnore jwtIgnore = handlerMethod.getBeanType().getAnnotation(JwtIgnore.class);
            if (jwtIgnore != null) {
                return true;
            }
            jwtIgnore = handlerMethod.getMethodAnnotation(JwtIgnore.class);
            if (jwtIgnore != null) {
                return true;
            }
        }
        if (HttpMethod.OPTIONS.equals(request.getMethod())) {
            response.setStatus(HttpServletResponse.SC_OK);
            return true;
        }
        // 获取请求头信息authorization信息
        final String authHeader = request.getHeader(Constants.AUTH_HEADER_KEY);

        if (!StringUtils.hasLength(authHeader)) {
            throw new AuthException(ResultCode.not_login.message);
        }
        // 验证token是否有效--无效已做异常抛出，由全局异常处理后返回对应信息
        Claims claims = JwtTokenUtil.parseJWT(authHeader);
        // Token 放入当前ThreadLocal对象中
        JwtTokenUtil.putToken(authHeader);
        JwtTokenUtil.putClaims(claims);

        // 如果是APP，需要做单点，判断当前token是否存在
        String servletPath = request.getServletPath();
        if (servletPath.contains("/API/App")) {
            AppService appService = SpringContextUtil.getBean(AppService.class);
            ComResult result = appService.currentUser();
            if (!result.isSuccess()) {
                throw new AuthInvalidException(ResultCode.already_login.message);
            }
        }
        return true;
    }


    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        // 当前servlet生命周期结束前，清除当前ThreadLocal中的数据
        JwtTokenUtil.removeLocalMap();
        super.afterCompletion(request, response, handler, ex);
    }
}
