package com.chinaunicom.ams.thirdpary.aliyun.compose;

import com.aliyun.dysmsapi20170525.Client;
import com.aliyun.dysmsapi20170525.models.SendSmsRequest;
import com.aliyun.dysmsapi20170525.models.SendSmsResponse;
import com.aliyun.teaopenapi.models.Config;
import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.common.springconfig.AmsSmsConfig;
import com.chinaunicom.ams.common.util.JsonUtil;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
public class AliyunSms {

    @Resource
    private JsonUtil jsonUtil;
    @Resource
    private AmsSmsConfig amsSmsConfig;

    private Client mnsClient;

    private static final String TEMPLATE_INJECT_CODE = "code";
    private static final String TEMPLATE_INJECT_TIME = "time";

    /**
     * 初始化方法
     */
    @PostConstruct
    @ConditionalOnProperty(name = "ams.sms.provider", value = "aliyun")
    public synchronized void initClient() throws Exception {
        log.info("初始化阿里云短信服务!");
        if (null == mnsClient) {
            String accessKeyId = amsSmsConfig.getAliyunAccessKeyId();
            String accessKeySecret = amsSmsConfig.getAliyunAccessKeySecret();

            Config config = new Config()
                    // 您的AccessKey ID
                    .setAccessKeyId(accessKeyId)
                    // 您的AccessKey Secret
                    .setAccessKeySecret(accessKeySecret);
            // 访问的域名
            config.endpoint = "dysmsapi.aliyuncs.com";
            mnsClient = new Client(config);
        }
    }

    /**
     * 发送短信验证码
     *
     * @param captcha      验证码
     * @param phoneNumbers 手机号，用逗号分隔
     * @return
     */
    public ComResult sendCaptchaSms(String captcha, String phoneNumbers) {
        Map<String, String> templateParams = new HashMap<>();
        templateParams.put(TEMPLATE_INJECT_CODE, captcha);
        return sendSms(phoneNumbers, templateParams, amsSmsConfig.getAliyunCodeTemplate());
    }


    private ComResult sendSms(String phoneNumbers, Map<String, String> templateParams, String templateCode) {
        ComResult<SendSmsResponse> result = ComResult.<SendSmsResponse>builder().success(true).message("短信发送成功").build();
        if (!StringUtils.hasLength(phoneNumbers)) {
            result.setSuccess(false);
            result.setMessage("手机号码不能为空!");
        }

        if (result.isSuccess()) {
            try {
                initClient();
                log.info("向手机号码{}发送短信, 参数为：{}", phoneNumbers, templateParams);

                // 创建API请求并设置参数
                SendSmsRequest sendSmsReq = new SendSmsRequest()
                        .setPhoneNumbers(phoneNumbers)
                        .setTemplateCode(templateCode)
                        .setSignName(amsSmsConfig.getAliyunSmsSign())
                        .setTemplateParam(jsonUtil.convertBeanToJson(templateParams));
                result.setData(mnsClient.sendSms(sendSmsReq));
            } catch (Exception e) {
                result.setSuccess(false);
                log.error("系统异常, 阿里云服务响应错误!{}", e.getMessage());
            }
        }
        return result;
    }
}
