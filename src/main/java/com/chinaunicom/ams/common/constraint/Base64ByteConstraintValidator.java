package com.chinaunicom.ams.common.constraint;

import com.chinaunicom.ams.common.annotation.Base64ByteData;
import com.chinaunicom.ams.common.constant.FileSizeUnit;
import com.chinaunicom.ams.common.util.FileUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.tomcat.util.codec.binary.Base64;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

/**
 * 自定义文件BASE64字节码验证器
 *
 * @author：zhitong.cao 2021-03-01 09:11:41
 */
@Slf4j
@Component
public class Base64ByteConstraintValidator implements ConstraintValidator<Base64ByteData, String> {

    private boolean validBase64;
    private boolean validDataLen;
    private long limitSize;
    private FileSizeUnit limitUnit;

    @Override
    public void initialize(Base64ByteData constraintAnnotation) {
        validBase64 = constraintAnnotation.base64Valid();
        validDataLen = constraintAnnotation.dataLenValid();
        limitSize = constraintAnnotation.limitSize();
        limitUnit = constraintAnnotation.limitUnit();
    }

    @Override
    public boolean isValid(String base64ByteData, ConstraintValidatorContext constraintValidatorContext) {
        // base64加密
        if (validBase64 && StringUtils.hasLength(base64ByteData)) {
            if (base64ByteData.lastIndexOf(",") != -1) {
                base64ByteData = base64ByteData.substring(base64ByteData.lastIndexOf(",") + 1);
            }
            if (!Base64.isBase64(base64ByteData)) {
                log.error("当前字段[{}]不是base64加密!", base64ByteData);
                return false;
            }
        }

        // 文件大小限制
        if (validDataLen) {
            byte[] docBytes = null;
            if (ObjectUtils.isEmpty(docBytes)) {
                docBytes = Base64.decodeBase64(base64ByteData);
            }

            final int fileSize = docBytes.length;
            final Long fileLimitByte = FileUtil.fileSizeConvert(limitSize, limitUnit.name(), FileSizeUnit.B.name());
            if (fileLimitByte - fileSize < 0) {
                constraintValidatorContext.buildConstraintViolationWithTemplate(
                        String.format("文件大小超过%s限制!", limitSize + limitUnit.name())).addConstraintViolation();
                return false;
            }
        }
        return true;
    }
}
