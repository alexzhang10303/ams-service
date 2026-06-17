package com.chinaunicom.ams.common.aspect;

import com.chinaunicom.ams.common.exception.*;
import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.common.result.ResultCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.servlet.NoHandlerFoundException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.ValidationException;
import java.time.DateTimeException;

import static com.chinaunicom.ams.common.result.ResultCode.required_miss;
import static com.chinaunicom.ams.common.result.ResultCode.system_error;

/**
 * RestController统一异常处理
 */
@Slf4j
@ControllerAdvice
public class ControllerExceptionAdvice {

    @ExceptionHandler(value = ParamException.class)
    @ResponseBody
    public ComResult handler(HttpServletRequest req, ParamException e) throws Exception {
        log.error("系统处理异常, 缺少必要的参数{}", e.getMessage());
        return ComResult.builder().success(false).code(required_miss.code)
                .message(required_miss.message + e.getMessage()).build();
    }

    @ExceptionHandler(value = ParamTypeException.class)
    @ResponseBody
    public ComResult handler(HttpServletRequest request, ParamTypeException e) throws Exception {
        log.error("系统处理异常, 参数类型转换错误{}", e.getMessage());
        return ComResult.builder().success(false).code(system_error.code).message(e.getMessage()).build();
    }

    /**
     * 参数转换错误异常拦截
     *
     * @param request
     * @param e
     * @return
     */
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseBody
    public ComResult handler(HttpServletRequest request, IllegalArgumentException e) {
        e.printStackTrace();
        log.error("系统处理异常, 参数转换错误{}", e.getMessage());
        return ComResult.builder().success(false).code(system_error.code).message("系统处理异常：" + e.getMessage()).build();
    }

    @ExceptionHandler(ClassCastException.class)
    @ResponseBody
    public ComResult handler(HttpServletRequest request, ClassCastException e) {
        e.printStackTrace();
        log.error("系统处理异常, 类型转换异常{}", e.getMessage());
        return ComResult.builder().success(false).code(system_error.code).message("系统处理异常：" + e.getMessage()).build();
    }


    /**
     * 空指针异常
     *
     * @param request
     * @param e
     * @return
     */
    @ExceptionHandler(NullPointerException.class)
    @ResponseBody
    public ComResult handler(HttpServletRequest request, NullPointerException e) {
        e.printStackTrace();
        return ComResult.builder().success(false).code(system_error.code).message("系统处理异常：" + e.getMessage()).build();
    }

    /**
     * Json参数转换错误异常拦截
     *
     * @param request
     * @param e
     * @return
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseBody
    public ComResult handler(HttpServletRequest request, HttpMessageNotReadableException e) {
        log.error("系统处理异常,无效的Json请求{}", e.getMessage());
        return ComResult.builder().success(false).code(system_error.code).message("系统处理异常:无效的Json请求!").build();
    }

    /**
     * Content type错误异常拦截
     *
     * @param request
     * @param e
     * @return
     */
    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    @ResponseBody
    public ComResult handler(HttpServletRequest request, HttpMediaTypeNotSupportedException e) {
        log.error("系统处理异常,无效content-type{}", e.getMessage());
        return ComResult.builder().success(false).code(system_error.code).message("系统处理异常,无效content-type!").build();
    }

    /**
     * Request method错误异常拦截
     *
     * @param request
     * @param e
     * @return
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    @ResponseBody
    public ComResult handler(HttpServletRequest request, HttpRequestMethodNotSupportedException e) {
        log.error("系统处理异常, 无效的RequestMethod{}", e.getMessage());
        return ComResult.builder().success(false).code(system_error.code).message("系统处理异常, 无效的RequestMethod!").build();
    }

    /**
     * 日期时间错误异常拦截: 一般是用错类
     *
     * @param request
     * @param e
     * @return
     */
    @ExceptionHandler(DateTimeException.class)
    @ResponseBody
    public ComResult handler(HttpServletRequest request, DateTimeException e) {
        log.error("系统处理异常,无效的时间格式选择{}", e.getMessage());
        return ComResult.builder().success(false).code(system_error.code).message("系统处理异常,无效的时间格式选择!").build();
    }

    /**
     * 参数类型错误异常拦截
     *
     * @param request
     * @param e
     * @return
     */
    @ExceptionHandler(NumberFormatException.class)
    @ResponseBody
    public ComResult handler(HttpServletRequest request, NumberFormatException e) {
        log.error("系统处理异常, 无效的数字{}", e.getMessage());
        return ComResult.builder().success(false).code(system_error.code).message("系统处理异常, 无效的数字!").build();
    }

    /**
     * 字符串转换错误异常拦截
     *
     * @param request
     * @param e
     * @return
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseBody
    public ComResult handler(HttpServletRequest request, MethodArgumentTypeMismatchException e) {
        log.error("系统处理异常, 参数类型错误{}", e.getMessage());
        return ComResult.builder().success(false).code(system_error.code).message("系统处理异常, 参数类型错误!").build();
    }

    /**
     * 数据库错误异常拦截
     *
     * @param request
     * @param e
     * @return
     */
    @ExceptionHandler(DataAccessException.class)
    @ResponseBody
    public ComResult handler(HttpServletRequest request, DataAccessException e) {
        log.error("系统处理异常, 数据库操作失败{}", e);
        return ComResult.builder().success(false).code(system_error.code).message("系统处理异常, 数据库操作失败!").build();
    }

    /**
     * 手动抛出异常回滚事务拦截
     *
     * @param request
     * @param e
     * @return
     */
    @ExceptionHandler(TransactionException.class)
    @ResponseBody
    public ComResult handler(HttpServletRequest request, TransactionException e) {
        log.error("系统处理异常, 手动回滚事务{}", e.getMessage());
        return ComResult.builder().success(false).code(system_error.code).message("系统处理异常, 手动回滚事务!").build();
    }

    /**
     * 自定义validation异常拦截：代码手动抛出异常拦截
     *
     * @param request
     * @param e
     * @return
     */
    @ExceptionHandler(com.chinaunicom.ams.common.exception.ValidationException.class)
    @ResponseBody
    public ComResult handler(HttpServletRequest request, com.chinaunicom.ams.common.exception.ValidationException e) {
        log.error("系统处理异常, 手动校验参数失败{}", e.getMessage());
        return ComResult.builder().success(false).code(system_error.code).message("系统处理异常:" + e.getMessage()).build();
    }

    /**
     * validation异常拦截：一般是错误配置导致
     *
     * @param request
     * @param e
     * @return
     */
    @ExceptionHandler(ValidationException.class)
    @ResponseBody
    public ComResult handler(HttpServletRequest request, ValidationException e) {
        log.error("系统处理异常,参数校验错误{}", e.getMessage());
        return ComResult.builder().success(false).code(system_error.code).message("系统处理异常,参数校验错误!").build();
    }

    /**
     * 统一数据验证拦截器
     *
     * @param request
     * @param e
     * @return
     */
    @ExceptionHandler({BindException.class})
    @ResponseBody
    public ComResult handler(HttpServletRequest request, BindException e) {
        log.error("系统处理异常, 参数绑定异常{}", e.getMessage());
        return formatFieldError(e.getBindingResult());
    }

    /**
     * 统一数据验证拦截器
     *
     * @param request
     * @param e
     * @return
     */
    @ExceptionHandler({MethodArgumentNotValidException.class})
    @ResponseBody
    public ComResult handler(HttpServletRequest request, MethodArgumentNotValidException e) {
        log.error("系统处理异常, 参数校验异常{}", e.getMessage());
        return formatFieldError(e.getBindingResult());
    }

    /**
     * 处理BindingResult错误信息
     *
     * @param bindingResult
     * @return 统一的BasicResponse结果
     */
    private ComResult formatFieldError(BindingResult bindingResult) {
        StringBuilder fieldErrors = new StringBuilder();
        for (FieldError fieldError : bindingResult.getFieldErrors()) {
            if (fieldErrors.indexOf(fieldError.getDefaultMessage()) == -1) {
                fieldErrors.append(fieldError.getDefaultMessage());
            }
        }
        return ComResult.builder().success(false).code(system_error.code).message(fieldErrors.toString()).build();
    }

    /**
     * 参数不匹配
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    @ResponseBody
    public ComResult handle(MissingServletRequestParameterException e) {
        log.error("系统处理异常,参数不匹配{}", e.getMessage());
        return ComResult.builder().success(false).code(system_error.code).message("系统处理异常, 缺少请求参数!").build();
    }

    /**
     * 参数不匹配
     */
    @ExceptionHandler(NoHandlerFoundException.class)
    @ResponseBody
    public ComResult handle(NoHandlerFoundException e) {
        log.error("系统处理异常,没有找到处理Handler{}", e.getMessage());
        return ComResult.builder().success(false).code(system_error.code).message("系统处理异常,没有找到处理Handler!").build();
    }

    /**
     * 上传文件大小超过限制
     *
     * @param e
     * @return
     */
    @ExceptionHandler(MaxUploadSizeExceededException.class)
    @ResponseBody
    public ComResult handle(MaxUploadSizeExceededException e) {
        log.error("系统处理异常,上传文件超过大小限制{}", e.getMessage());
        return ComResult.builder().success(false).code(system_error.code).message("系统处理异常,上传文件超过大小限制!").build();
    }


    /**
     * 处理没有登录
     */
    @ExceptionHandler(AuthException.class)
    @ResponseBody
    public ComResult handleOtherException(HttpServletResponse response,AuthException e) {
        // 打印异常信息
        log.error(e.getMessage());
        return ComResult.builder().code(ResultCode.not_login.code).message(ResultCode.not_login.message).success(false).build();
    }

    /**
     * APP其他设备登录
     */
    @ExceptionHandler(AuthInvalidException.class)
    @ResponseBody
    public ComResult handleOtherException(AuthInvalidException e) {
        // 打印异常信息
        log.error(e.getMessage());
        return ComResult.builder().code(ResultCode.single_point_login.code).message(ResultCode.single_point_login.message).success(false).build();
    }

    /**
     * 处理Token超时
     */
    @ExceptionHandler(AuthTimeoutException.class)
    @ResponseBody
    public ComResult handleOtherException(HttpServletResponse response, AuthTimeoutException e) {
        // 打印异常信息
        log.error(e.getMessage());
        return ComResult.builder().code(ResultCode.login_failed.code).message(ResultCode.login_failed.message).success(false).build();
    }

}
