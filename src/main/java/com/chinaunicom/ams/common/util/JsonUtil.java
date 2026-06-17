package com.chinaunicom.ams.common.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JavaType;
import com.chinaunicom.ams.common.component.json.JacksonMapperEnhance;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

/**
 * Json转换工具类
 */
@Slf4j
@Component
public class JsonUtil {

    private JacksonMapperEnhance objectMapper = new JacksonMapperEnhance();

    /**
     * Json转换为JavaBean
     *
     * @param jsonText
     * @param clazz
     * @return
     * @throws IOException
     */
    public <T> T convertJsonToBean(String jsonText, Class<T> clazz) throws IOException {
        return objectMapper.readValue(jsonText, clazz);
    }

    /**
     * json数组转为指定bean的list
     *
     * @param jsonText
     * @param clazz
     * @param collectionClass
     * @param <T>
     * @return
     * @throws IOException
     */
    public <T> List<T> convertJsonToBeanList(String jsonText, Class<T> clazz, Class collectionClass) throws IOException {
        JavaType collectionType = objectMapper.getTypeFactory().constructParametricType(collectionClass, clazz);
        return objectMapper.readValue(jsonText, collectionType);
    }

    /**
     * Java对象转Json
     *
     * @param object
     * @return
     * @throws JsonProcessingException
     */
    public String convertBeanToJson(Object object) {
        try {
            return objectMapper.writeValueAsString(object);
        } catch (JsonProcessingException e) {
            log.error("对象转Json失败{}", e.getMessage());
        }
        return "";
    }
}
