package com.chinaunicom.ams.common.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;

import java.lang.reflect.Field;
import java.util.*;

/**
 * @description: EasyPoi验证工具类
 * @date: 2020-11-15 14:48
 * @copyright: Caozhitong 2020, All Rights Reserved.
 */
public class ValidationUtil {

    public static String getValidateErrMsg(Class clazz, String validatorMessage) {
        StringBuilder builder = new StringBuilder();

        Set<String> fieldNames = getExcelAnnotation(clazz);
        String[] splitMessage = validatorMessage.split(",");
        for (String message : splitMessage) {
            String newMessage = message;
            for (String fieldName : fieldNames) {
                if (message.startsWith(fieldName)) {
                    newMessage = message.replaceFirst(fieldName, "");
                    break;
                }
            }
            builder.append(newMessage).append(",");
        }
        return builder.substring(0, builder.length() - 1);
    }

    /**
     * 获取某个类的包含某个注解的所有名称
     *
     * @param objClass
     * @return
     */
    public static Set<String> getExcelAnnotation(Class objClass) {
        List<Field> fields = new ArrayList<>(Arrays.asList(objClass.getDeclaredFields()));
        Class superClass = objClass.getSuperclass();
        if (superClass != null) {
            fields.addAll(Arrays.asList(superClass.getDeclaredFields()));
        }
        Set<String> fieldNames = new HashSet<>();
        for (Field field : fields) {
            if (field.isAnnotationPresent(Excel.class)) {
                String fieldName = field.getAnnotation(Excel.class).name();
                if (!fieldNames.contains(fieldName)) {
                    fieldNames.add(fieldName);
                }
            }
        }
        return fieldNames;
    }

}
