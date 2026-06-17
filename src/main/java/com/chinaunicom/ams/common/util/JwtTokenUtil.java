package com.chinaunicom.ams.common.util;

import com.chinaunicom.ams.common.constant.Constants;
import com.chinaunicom.ams.common.exception.AuthTimeoutException;
import io.jsonwebtoken.*;
import lombok.extern.slf4j.Slf4j;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.xml.bind.DatatypeConverter;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * @description JWT工具类，生成及解析token
 * @ClassName: JwtTokenUtil
 * @date: 2020/7/16 16:55
 * @Copyright:
 */
@Slf4j
public class JwtTokenUtil {

    private static final String claim_user_id = "userId";
    private static final String claim_group_id = "groupId";

    private static ThreadLocal<Map<String, Object>> mapThreadLocal = new ThreadLocal() {{
        set(new HashMap<>());
    }};


    /**
     * 解析jwt
     *
     * @param jsonWebToken
     * @return
     */
    public static Claims parseJWT(String jsonWebToken) throws Exception {
        try {
            Claims claims = Jwts.parser()
                    .setSigningKey(generalKey())
                    .parseClaimsJws(jsonWebToken).getBody();
            return claims;
        } catch (ExpiredJwtException eje) {
            throw new AuthTimeoutException("token已过期！");
        } catch (Exception e) {
            throw new AuthTimeoutException("token已过期！");
        }
    }

    private static SecretKey generalKey() {
        // 生成签名密钥
        byte[] apiKeySecretBytes = DatatypeConverter.parseBase64Binary(Constants.JWT_SECERT);
        return new SecretKeySpec(apiKeySecretBytes, SignatureAlgorithm.HS256.getJcaName());
    }

    /**
     * 构建jwt
     *
     * @param userId  用户ID
     * @param groupId 机构ID
     * @return
     */
    public static String createJWT(Long userId, Long groupId) throws Exception {
        try {
            long nowMillis = System.currentTimeMillis();
            Date now = new Date(nowMillis);

            //添加构成JWT的参数
            JwtBuilder builder = Jwts.builder().setHeaderParam("typ", "JWT")
                    // 可以将基本不重要的对象信息放到claims
                    .claim(claim_user_id, userId)
                    .claim(claim_group_id, groupId)
                    // 使用HS256加密算法
                    .signWith(SignatureAlgorithm.HS256, generalKey());
            //添加Token过期时间（毫秒）
            int TTLMillis = Constants.JWT_TTL;
            if (TTLMillis >= 0) {
                long expMillis = nowMillis + TTLMillis;
                Date exp = new Date(expMillis);
                builder.setExpiration(exp)  // 是一个时间戳，代表这个JWT的过期时间；
                        .setNotBefore(now); // 是一个时间戳，代表这个JWT生效的开始时间，意味着在这个时间之前验证JWT是会失败的
            }
            return builder.compact();
        } catch (Exception e) {
            log.error("签名失败", e);
            throw new Exception("签名失败", e);
        }
    }


    /**
     * 是否已过期
     *
     * @param token
     * @return
     */
    public static boolean isExpired(String token) throws Exception {
        return parseJWT(token).getExpiration().before(new Date());
    }

    /**
     * ThreadLocal 放入对象
     *
     * @param key
     * @param value
     */
    public static void set(String key, Object value) {
        Map<String, Object> map = mapThreadLocal.get();
        if (map == null) {
            map = new HashMap<>();
            mapThreadLocal.set(map);
        }
        map.put(key, value);
    }

    /**
     * ThreadLocal 取出对象
     *
     * @param key
     * @return
     */
    public static Object get(String key) {
        Map<String, Object> map = mapThreadLocal.get();
        if (map == null) {
            map = new HashMap<>();
            mapThreadLocal.set(map);
        }
        return map.get(key);
    }

    public static void putClaims(Claims claims) {
        set(Constants.GLOBAL_USER_ID, claims.get(claim_user_id));
        set(Constants.GLOBAL_GROUP_ID, claims.get(claim_group_id));
    }

    public static void putToken(String token) {
        set(Constants.TOKEN_KEY, token);
    }

    public static String getToken() {
        return String.valueOf(get(Constants.TOKEN_KEY));
    }

    public static Long getGlobalUserId() {

        //DEBUG模式固定返回
        if (Constants.IS_DEBUG)
        {
            return 1L;
        }

        return Long.parseLong(String.valueOf(get(Constants.GLOBAL_USER_ID)));
    }

    public static Long getGlobalGroupId() {

        //DEBUG模式固定返回
        if (Constants.IS_DEBUG)
        {
            return 1L;
        }


        return Long.parseLong(String.valueOf(get(Constants.GLOBAL_GROUP_ID)));
    }

    /**
     * 清除當前ThreadLocal內容
     */
    public static void removeLocalMap() {
        mapThreadLocal.remove();
    }
}
