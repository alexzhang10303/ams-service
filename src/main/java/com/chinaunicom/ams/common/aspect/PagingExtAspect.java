package com.chinaunicom.ams.common.aspect;

import com.github.pagehelper.PageHelper;
import com.chinaunicom.ams.common.page.IPageInfo;
import com.chinaunicom.ams.common.page.PageModel;
import com.chinaunicom.ams.common.exception.ParamException;
import com.chinaunicom.ams.common.result.ParamMap;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

import java.lang.reflect.Method;

/**
 * 分页增强拦截器：自动根据请求参数和返回参数处理分页
 */
@Aspect
@Slf4j
@Component
public class PagingExtAspect {

    // 每次查询的最大限制数量
    private static final Integer PAGE_SIZE_LIMIT = 200000;

    @Pointcut("execution(* com.chinaunicom.*.mapper..*.*(..))")
    public void mapperAspect() {
    }

    @Around(value = "mapperAspect()")
    public Object intercept(ProceedingJoinPoint joinPoint) throws Throwable {
        Method method = ((MethodSignature) joinPoint.getSignature()).getMethod();
        // 1. 判断方法返回值是否是Page类型
        if (method.getReturnType().equals(IPageInfo.class)) {
            // 2. 判断请求参数中是否有PageModel类型的参数
            Object[] args = joinPoint.getArgs();
            for (Object object : args) {
                if (object != null && (PageModel.class.isAssignableFrom(object.getClass())
                        || ParamMap.class.isAssignableFrom(object.getClass()))) {
                    Integer page = null;
                    Integer pageSize = null;
                    if (PageModel.class.isAssignableFrom(object.getClass())) {
                        PageModel pageModel = (PageModel) object;
                        page = pageModel.getPage();
                        pageSize = pageModel.getPageSize();
                    } else if (ParamMap.class.isAssignableFrom(object.getClass())) {
                        ParamMap paramMap = (ParamMap) object;
                        page = paramMap.getIntegerValue("page");
                        pageSize = paramMap.getIntegerValue("pageSize");
                    }
                    try {
                        Assert.notNull(page, "分页参数[当前页]不能为空");
                        Assert.notNull(pageSize, "分页参数[分页大小]不能为空");
                        Assert.isTrue(pageSize <= PAGE_SIZE_LIMIT, "分页参数[分页大小]太大");
                    } catch (Exception e) {
                        throw new ParamException(e);
                    }
                    if (pageSize == -1) {
                        pageSize = PAGE_SIZE_LIMIT;
                    }
                    // 设置请求参数
                    PageHelper.startPage(page, pageSize);
                    break;
                } else {
                    throw new ParamException("分页信息不对，入参JavaBean未继承PageModel");
                }
            }
        }
        return joinPoint.proceed();
    }
}
