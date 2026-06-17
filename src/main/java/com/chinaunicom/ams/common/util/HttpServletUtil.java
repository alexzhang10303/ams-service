package com.chinaunicom.ams.common.util;

import lombok.extern.slf4j.Slf4j;

import javax.servlet.http.HttpServletRequest;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

/**
 * HttpServlet工具类
 */
@Slf4j
public class HttpServletUtil {

    /**
     * 获取inputStream中的数据
     *
     * @param is
     * @return
     */
    public static String inputStreamToString(InputStream is) {
        StringBuilder stringBuilder = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(is, "UTF-8"))) {
            String line = null;
            while ((line = reader.readLine()) != null) {
                stringBuilder.append(line);
            }
        } catch (Exception e) {
            log.error("获取inputStream中的数据出错." + e);
        }
        return stringBuilder.toString();
    }

    /**
     * 解析request中所有参数
     *
     * @param request
     */
    public static Map<String, String> getRequestParams(HttpServletRequest request) {
        Map<String, String> params = new HashMap<String, String>();
        Enumeration<?> enumeration = request.getParameterNames();
        if (null != enumeration) {
            while (enumeration.hasMoreElements()) {
                String en = (String) enumeration.nextElement();
                String value = request.getParameter(en);
                params.put(en, value);
            }
        }
        return params;
    }
}
