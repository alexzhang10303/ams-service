package com.chinaunicom.ams.common.result;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 公共返回结果
 * Builder提供builder模式, 可以使用 ComResult.builder
 *
 * @see Builder
 */
@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("公共返回参数")
@SuppressWarnings("rawtypes")
public class ComResult<T> implements Serializable {

    /**
     * 是否成功
     */
    @ApiModelProperty("是否成功")
    private boolean success;

    /**
     * 返回码
     */
    @ApiModelProperty("返回码")
    private int code;

    /**
     * 执行结果数据
     */
    @ApiModelProperty("执行结果数据")
    private T data;

    /**
     * 执行消息(包括成功、失败消息)
     */
    @ApiModelProperty("执行消息(包括成功、失败消息)")
    private String message;

    public static ComResult error() {
        return error(null);
    }

    public static ComResult error(Object obj) {
        return error(-1, "未能正确执行", obj);
    }

    public static ComResult error(int code, String msg) {
        return error(code, msg, "");
    }

    public static ComResult error(int code, String msg, Object obj) {
        return ComResult.builder().success(false).code(code).message(msg).data(obj).build();
    }

    public static ComResult success() {
        return success(null);
    }

    public static ComResult success(Object obj) {
        return success("正确执行", obj);
    }

    public static ComResult success(String msg, Object obj) {
        return success(0, msg, obj);
    }

    public static ComResult success(int code, String msg, Object obj) {
        return ComResult.builder().success(true).code(code).message(msg).data(obj).build();
    }
}
