package com.chinaunicom.ams.common.component.json;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.PrettyPrinter;
import com.fasterxml.jackson.core.util.DefaultIndenter;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalTimeSerializer;
import com.chinaunicom.ams.common.constant.DatetimePattern;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.TimeZone;

/**
 * 自定义的Jackson的ObjectMapper
 *
 * @author：Caozhitong. Created in 2019/01/18 15:20
 */
public class JacksonMapperEnhance extends ObjectMapper {
    public JacksonMapperEnhance() {
        super();

        // 序列化时带根节点, 被序列化对象必须配置@JsonRootName
        // this.enable(SerializationFeature.WRAP_ROOT_VALUE);

        // 反序列化带根节点的Json, 反序列化对象必须配置@JsonRootName
        // this.configure(DeserializationFeature.UNWRAP_ROOT_VALUE, true);

        // 禁止出现未知属性抛出异常
        this.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        // 为null字段时不显示
        this.setSerializationInclusion(JsonInclude.Include.ALWAYS);
        // 禁止换行符
        PrettyPrinter prettyPrinter = this.getSerializationConfig().getDefaultPrettyPrinter();
        DefaultPrettyPrinter defaultPrettyPrinter = (DefaultPrettyPrinter) prettyPrinter;
        DefaultPrettyPrinter.Indenter indenter = new DefaultIndenter("", "");
        defaultPrettyPrinter.indentArraysWith(indenter);
        defaultPrettyPrinter.indentObjectsWith(indenter);

        // 处理java8日期
        JavaTimeModule javaTimeModule = new JavaTimeModule();
        javaTimeModule.addSerializer(LocalDate.class, new LocalDateSerializer(DateTimeFormatter.ofPattern(DatetimePattern.CHINA_FORMAT_DAY1.pattern())));
        javaTimeModule.addSerializer(LocalTime.class, new LocalTimeSerializer(DateTimeFormatter.ofPattern(DatetimePattern.CHINA_FORMAT_TIME1.pattern())));
        javaTimeModule.addSerializer(LocalDateTime.class, new LocalDateTimeSerializer(DateTimeFormatter.ofPattern(DatetimePattern.CHINA_FORMAT_DATETIME1.pattern())));
        javaTimeModule.addDeserializer(LocalDate.class, new LocalDateDeserializer(DateTimeFormatter.ofPattern(DatetimePattern.CHINA_FORMAT_DAY1.pattern())));
        javaTimeModule.addDeserializer(LocalTime.class, new LocalTimeDeserializer(DateTimeFormatter.ofPattern(DatetimePattern.CHINA_FORMAT_TIME1.pattern())));
        javaTimeModule.addDeserializer(LocalDateTime.class, new LocalDateTimeDeserializer(DateTimeFormatter.ofPattern(DatetimePattern.CHINA_FORMAT_DATETIME1.pattern())));
        this.registerModules(javaTimeModule);

        // 配置时区
        this.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        this.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));

        SimpleModule simpleModule = new SimpleModule();
        // Long太长精度丢失问题
        simpleModule.addSerializer(Long.TYPE, ToStringSerializer.instance);
        simpleModule.addSerializer(Long.class, ToStringSerializer.instance);

        // 处理double金额保留2位小数
        simpleModule.addSerializer(Double.TYPE, JacksonIDoubleSerialize.instance);
        simpleModule.addSerializer(Double.class, JacksonIDoubleSerialize.instance);
        this.registerModules(simpleModule);
    }
}
