package com.chinaunicom.ams.common.constant;

/**
 * 常量类
 *
 * @author: Caozhitong
 * @sice: Created by 2020-03-05 上午 10:53
 * @version: 1.0.0
 */
public class Constants {

    /**
     * DEBUG_FG
     */
    public static final Boolean IS_DEBUG = false;
    // public static final Boolean IS_DEBUG = true;


    //初始密码（123456）加密字串
    public static final String INIT_PWD = "49ba59abbe56e057";


    /**
     * JWT密匙
     */
    public static final String JWT_SECERT = "8677df7fc3a34e26a61c034d5ec8245d";

    public static final String AUTH_HEADER_KEY = "Authorization";

    public static final String TOKEN_KEY = "REQUEST_TOKEN";

    public static final String GLOBAL_USER_ID = "GLOBAL_USER_ID";

    public static final String GLOBAL_GROUP_ID = "GLOBAL_GROUP_ID";

    public static final String GLOBAL_USER_NAME = "GLOBAL_USER_NAME";

    public static final String GLOBAL_GROUP_NAME = "GLOBAL_GROUP_NAME";

    /**
     * JWT token有效时间: 7天
     */
    public static final int JWT_TTL = 604800000;

    public static final Long NO_MENU_SELECTION_ID = -1L;

    //账号状态
    public enum UserStatus {

        UNLOCKED(0L, "开启"),
        LOCKED(1L, "锁定");

        public Long code;
        public String desc;

        UserStatus(Long code, String desc) {
            this.code = code;
            this.desc = desc;
        }
    }


    public enum TemplateEnum {

        CUSTOMER_IMPORT("customer", "客户批量导入模板.xlsx"),
        WHILTE_LIST_IMPORT("whilte_list", "白名单导入模板.xlsx"),
        GIFT_IMPORT("gift", "礼品批量导入模板.xlsx"),
        OCX_ZIP("ocx", "ocx.tar"),

        ;
        private String name;
        private String fileName;

        TemplateEnum(String name, String fileName) {
            this.name = name;
            this.fileName = fileName;
        }

        public static String convertTemplateNameToFile(String name) {
            for (TemplateEnum template : TemplateEnum.values()) {
                if (name.equals(template.name)) {
                    return template.fileName;
                }
            }
            return "";
        }
    }

}
