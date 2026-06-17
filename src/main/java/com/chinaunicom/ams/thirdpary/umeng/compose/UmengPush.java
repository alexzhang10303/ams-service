package com.chinaunicom.ams.thirdpary.umeng.compose;

import com.chinaunicom.ams.common.component.HttpWebClient;
import com.chinaunicom.ams.common.component.IdWorker;
import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.common.springconfig.AmsPushConfig;
import com.chinaunicom.ams.common.util.JsonUtil;
import com.chinaunicom.ams.thirdpary.umeng.common.UmengConstant;
import com.chinaunicom.ams.thirdpary.umeng.dto.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @description: U盟推送
 * @date: 2021-05-19 22:22
 * @author: Caozhitong
 * @copyright: 2021, All Rights Reserved.
 */
@Slf4j
@Component
public class UmengPush {

    @Value("${spring.profiles.active}")
    private String active;
    @Resource
    private HttpWebClient httpWebClient;
    @Resource
    private JsonUtil jsonUtil;
    @Resource
    private IdWorker idWorker;
    @Resource
    private AmsPushConfig amsPushConfig;

    /**
     * 安卓推送
     *
     * @param deviceId 设备Device Token
     * @param ticker   副标题
     * @param title    标题
     * @param message  推送消息
     * @return
     */
    public ComResult<PushResponse> sendAndroidUnicast(String deviceId, String ticker, String title, String message) {
        ComResult<PushResponse> result = ComResult.success();
        try {
            AndroidUnicast unicast = new AndroidUnicast(amsPushConfig.getUmengAndroidAppKey(), amsPushConfig.getUmengAndroidAppSecret());
            unicast.setDeviceToken(deviceId);
            unicast.setTicker(ticker);
            unicast.setTitle(title);
            unicast.setText(message);
            unicast.goAppAfterOpen();
            unicast.setDisplayType(AndroidNotification.DisplayType.NOTIFICATION);
            unicast.setOutBizNo(String.valueOf(idWorker.nextId()));
            if (active.equals("prod")) {
                unicast.setProductionMode();
            } else {
                unicast.setTestMode();
            }
            unicast.setDescription(message);
            result = commonPush(unicast);
        } catch (Exception e) {
            result.setSuccess(false);
            log.error("Umeng推送异常:", e);
        }
        return result;
    }

    /**
     * IOS推送
     *
     * @param deviceId 设备Device Token
     * @param ticker   副标题
     * @param title    标题
     * @param message  推送消息
     * @return
     */
    public ComResult<PushResponse> sendIOSUnicast(String deviceId, String ticker, String title, String message) {
        ComResult<PushResponse> result = ComResult.success();
        try {
            IOSUnicast unicast = new IOSUnicast(amsPushConfig.getUmengIosAppKey(), amsPushConfig.getUmengIosAppSecret());
            unicast.setDeviceToken(deviceId);
            unicast.setAlert(title, ticker, message);

            unicast.setBadge(0);
            unicast.setSound("default");
            unicast.setOutBizNo(String.valueOf(idWorker.nextId()));
            if (active.equals("prod")) {
                unicast.setProductionMode();
            } else {
                unicast.setTestMode();
            }
            unicast.setDescription(message);
            result = commonPush(unicast);
        } catch (Exception e) {
            result.setSuccess(false);
            log.error("Umeng推送异常:", e);
        }
        return result;
    }

    /**
     * 公共推送
     *
     * @param notification
     * @return
     */
    private ComResult<PushResponse> commonPush(UmengNotification notification) throws Exception {
        ComResult<PushResponse> result = ComResult.success();
        String timestamp = Integer.toString((int) (System.currentTimeMillis() / 1000));
        notification.setPredefinedKeyValue("timestamp", timestamp);
        String requestUrl = UmengConstant.host + UmengConstant.postPath;
        String postBody = notification.getPostBody();
        String sign = DigestUtils.md5Hex(("POST" + requestUrl + postBody + notification.getAppMasterSecret()).getBytes("utf8"));
        requestUrl = requestUrl + "?sign=" + sign;
        log.info("推送请求结果{}", postBody);
        String resultContent = httpWebClient.postRawJson(requestUrl, postBody, String.class, 25L);
        log.info("推送应答结果{}", resultContent);
        result.setData(jsonUtil.convertJsonToBean(resultContent, PushResponse.class));
        return result;
    }
}
