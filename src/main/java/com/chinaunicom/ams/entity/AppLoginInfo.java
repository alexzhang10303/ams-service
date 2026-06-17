package com.chinaunicom.ams.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import javax.persistence.*;
@Data
@Table(name = "tb_user_app_login_info")
public class AppLoginInfo implements Serializable {
    /**
     * 主键ID
     */
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 用户ID
     */
    @Column(name = "USER_ID")
    private Long userId;

    /**
     * OS系统：1-Android，2-iOS，3-其他
     */
    @Column(name = "MOBILE_OS")
    private Long mobileOs;

    /**
     * 设备号
     */
    @Column(name = "DEVICE_NO")
    private String deviceNo;

    /**
     * 极光推送ID
     */
    @Column(name = "MSG_ID")
    private String msgId;

    /**
     * 最新token
     */
    @Column(name = "APP_TOKEN")
    private String appToken;

    /**
     * 人脸识别留底照片url
     */
    @Column(name = "IMAGE_URL")
    private String imageUrl;

    /**
     * 最近登录时间
     */
    @Column(name = "LAST_LOGIN_DATE")
    private LocalDateTime lastLoginDate;

    /**
     * 验证码
     */
    @Column(name = "CAPTCHA")
    private String CAPTCHA;

    /**
     * 验证码过期时间
     */
    @Column(name = "EXPIRE_TIME")
    private LocalDateTime expireTime;

    private static final long serialVersionUID = 1L;

}