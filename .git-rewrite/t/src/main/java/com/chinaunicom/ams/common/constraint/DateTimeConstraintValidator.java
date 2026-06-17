package com.chinaunicom.ams.common.constraint;

import com.chinaunicom.ams.common.annotation.DateTime;
import com.chinaunicom.ams.common.constant.DatetimePattern;
import com.chinaunicom.ams.common.util.DateUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

/**
 * 自定义日期有效期验证器
 *
 * @author：zhitong.cao 2019-03-01 09:11:41
 */
@Slf4j
@Component
public class DateTimeConstraintValidator implements ConstraintValidator<DateTime, String> {

    private DatetimePattern datetimePattern;

    @Override
    public void initialize(DateTime constraintAnnotation) {
        datetimePattern = constraintAnnotation.pattern();
    }

    @Override
    public boolean isValid(String dateTimeStr, ConstraintValidatorContext constraintValidatorContext) {
        try {
            if (!StringUtils.isEmpty(dateTimeStr)) {
                DateUtil.formatStringToLocalDate(dateTimeStr, datetimePattern);
            }
        } catch (Exception e) {
            e.printStackTrace();
            log.info("不是有效的日期{}", e.getMessage());
            return false;
        }
        return true;
    }
}
