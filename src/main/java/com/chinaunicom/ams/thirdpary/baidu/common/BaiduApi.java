package com.chinaunicom.ams.thirdpary.baidu.common;

import com.chinaunicom.ams.thirdpary.baidu.dto.BaiduAccessToken;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @description: 百度的API
 * @date: 2021-03-31 15:07
 * @author: Caozhitong
 * @copyright: 2021, All Rights Reserved.
 */
public class BaiduApi {


    private static final String face_access_token_url = "https://aip.baidubce.com/oauth/2.0/token?"
            + "grant_type=client_credentials&client_id=%s&client_secret=%s";

    private static final String face_v3_match_url = "https://aip.baidubce.com/rest/2.0/face/v3/match?access_token=%s";

    private static final String map_v2_search_url = "http://api.map.baidu.com/place/v2/search?query=%s&region=%s&ak=%s&output=json";

    /**
     * 存放accessToken的map
     */
    public static final Map ACCESS_TOKEN_MAP = new ConcurrentHashMap(1);

    static {
        ACCESS_TOKEN_MAP.put("BAIDU_ACCESS_TOKEN", new BaiduAccessToken());
    }


    /**
     * 获取API AccessToken
     *
     * @return
     */
    public static BaiduAccessToken getAccessToken() {
        synchronized (ACCESS_TOKEN_MAP) {
            if (!ACCESS_TOKEN_MAP.containsKey("BAIDU_ACCESS_TOKEN")) {
                ACCESS_TOKEN_MAP.put("BAIDU_ACCESS_TOKEN", new BaiduAccessToken());
            }
        }
        return (BaiduAccessToken) ACCESS_TOKEN_MAP.get("BAIDU_ACCESS_TOKEN");
    }

    /**
     * 获取AccessToken获取url
     *
     * @param appId
     * @param appSecret
     * @return
     */
    public static String getFaceAccessTokenUrl(String appId, String appSecret) {
        return String.format(face_access_token_url, appId, appSecret);
    }

    /**
     * 获取人脸比对的url
     *
     * @return
     */
    public static String getFaceV3MatchUrl() {
        String accessToken = BaiduApi.getAccessToken().getCached_accessToken();
        return String.format(face_v3_match_url, accessToken);
    }

    /**
     * 获取地图搜索的url
     *
     * @return
     */
    public static String getMapV2MatchUrl(String ak,String query,String region) {

        return String.format(map_v2_search_url,query,region,ak);
    }
}
