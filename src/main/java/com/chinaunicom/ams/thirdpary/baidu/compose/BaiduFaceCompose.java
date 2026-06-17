package com.chinaunicom.ams.thirdpary.baidu.compose;

import com.chinaunicom.ams.common.component.HttpWebClient;
import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.common.util.JsonUtil;
import com.chinaunicom.ams.thirdpary.baidu.common.BaiduApi;
import com.chinaunicom.ams.thirdpary.baidu.common.BaiduConstant;
import com.chinaunicom.ams.thirdpary.baidu.common.BaiduFaceConfig;
import com.chinaunicom.ams.thirdpary.baidu.dto.BaiduAccessToken;
import com.chinaunicom.ams.thirdpary.baidu.dto.FaceMatchDto;
import lombok.extern.slf4j.Slf4j;
import org.apache.tomcat.util.codec.binary.Base64;
import org.springframework.boot.configurationprocessor.json.JSONObject;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @description: 百度人脸比对
 * @date: 2021-03-31 15:00
 * @author: Caozhitong
 * @copyright: 2021, All Rights Reserved.
 */
@Slf4j
@Component
public class BaiduFaceCompose {

    @Resource
    private JsonUtil jsonUtil;
    @Resource
    private HttpWebClient httpWebClient;
    @Resource
    private BaiduFaceConfig baiduFaceConfig;


    /**
     * 初始化识别客户端AccessToken
     */
    @PostConstruct
    private synchronized void refreshApiAccessToken() {
        String appKey = baiduFaceConfig.getApiKey();
        String secretKey = baiduFaceConfig.getSecretKey();

        log.info("百度人脸比对AccessToken获取");
        synchronized (BaiduApi.ACCESS_TOKEN_MAP) {
            BaiduAccessToken baiduAccessToken = BaiduApi.getAccessToken();
            if (StringUtils.isEmpty(baiduAccessToken.getCached_accessToken()) || !baiduAccessToken.getExpired().isAfter(Instant.now())) {
                ComResult<BaiduAccessToken> accessTokenResult = getAccessToken(appKey, secretKey);
                if (accessTokenResult.isSuccess()) {
                    baiduAccessToken.setExpired(baiduAccessToken.getExpired().plusSeconds(accessTokenResult.getData().getExpiresIn()));
                    baiduAccessToken.setCached_accessToken(accessTokenResult.getData().getAccessToken());
                    log.info("百度识别AccessToken更新为:{}, 失效时间为:{}", baiduAccessToken.getCached_accessToken(),
                            LocalDateTime.ofInstant(baiduAccessToken.getExpired(), ZoneId.systemDefault()));
                }
            }
        }
    }


    /**
     * 获取AccessToken
     *
     * @param appKey
     * @param secretKey
     * @return
     */
    private ComResult<BaiduAccessToken> getAccessToken(String appKey, String secretKey) {
        ComResult<BaiduAccessToken> result = ComResult.<BaiduAccessToken>builder().success(true).message(BaiduConstant.MSG_SUCCESS).build();
        String requestUrl = BaiduApi.getFaceAccessTokenUrl(appKey, secretKey);
        try {
            log.info("更新百度识别AccessToken!");
            result.setData(httpWebClient.get(requestUrl, BaiduAccessToken.class, 10L));
        } catch (Exception e) {
            log.error("第一次获取百度AccessToken超时, 重试:{}", e.getMessage());
            try {
                result.setData(httpWebClient.get(requestUrl, BaiduAccessToken.class, 10L));
            } catch (Exception ex) {
                log.error("第一次获取百度AccessToken超时, 重试:{}", ex.getMessage());
                result.setSuccess(false);
            }
        }
        return result;
    }


    /**
     * 人脸比对接口
     *
     * @param faceImg1
     * @param faceImg2
     * @return
     */
    public ComResult<FaceMatchDto> faceMathch(byte[] faceImg1, byte[] faceImg2) {
        ComResult result = ComResult.success();

        String validateMsg = validateBefore(faceImg1, faceImg2);
        if (StringUtils.hasLength(validateMsg)) {
            result.setSuccess(false);
            result.setMessage(validateMsg);
            return result;
        }

        List requestParam = new ArrayList();
        Map<String, String> paramMap1 = new HashMap<>();
        paramMap1.put("image", Base64.encodeBase64String(faceImg1));
        paramMap1.put("image_type", "BASE64");
//        paramMap1.add("face_type", "LIVE");
//        paramMap1.add("quality_control", "NONE");
//        paramMap1.add("liveness_control", "NONE");
        requestParam.add(paramMap1);
        Map<String, String> paramMap2 = new HashMap<>();
        paramMap2.put("image", Base64.encodeBase64String(faceImg2));
        paramMap2.put("image_type", "BASE64");
        requestParam.add(paramMap2);

        try {
            log.info("进行人脸比对, 图片大小{} | {} byte!", faceImg1.length, faceImg2.length);
            String requestUrl = BaiduApi.getFaceV3MatchUrl();
            String resultContent = httpWebClient.postJson(requestUrl, requestParam, String.class, 25L);
            log.info("识别应答结果{}", resultContent);

            JSONObject resultJson = new JSONObject(resultContent);
            if (!"0".equals(resultJson.get(BaiduConstant.ERROR_CODE).toString())) {
                result.setSuccess(false);
                result.setMessage("System error, " + resultJson.get(BaiduConstant.ERROR_MSG).toString());
            } else {
                result.setData(jsonUtil.convertJsonToBean(resultJson.getString("result"), FaceMatchDto.class));
            }
        } catch (Exception e) {
            log.error("人脸比对错误:{}", e.getMessage());
            result.setSuccess(false);
            result.setMessage("人脸比对错误：" + e.getMessage());
        }
        log.info("进行人脸比对结果：{}", result.toString());
        return result;
    }

    public Float getScale() {
        return baiduFaceConfig.getScale();
    }

    /**
     * 请求前验证数据
     *
     * @param imgBytes
     * @return
     */
    private String validateBefore(byte[]... imgBytes) {
        String result = null;
        if (!ObjectUtils.isEmpty(imgBytes)) {
            for (byte[] data : imgBytes) {
                if (ObjectUtils.isEmpty(data)) {
                    result = "识别的图像二进制不能为空!";
                    break;
                }
            }
        }
        refreshApiAccessToken();
        return result;
    }

}
