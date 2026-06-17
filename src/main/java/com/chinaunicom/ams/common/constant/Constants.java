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
    //public static final Boolean IS_DEBUG = true;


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
     * JWT token有效时间: 7天（单位：毫秒）
     */
    public static final int JWT_TTL = 604800000;

    public static final Long NO_MENU_SELECTION_ID = -1L;

    public static final int MAX_INPUT_COUNT = 1500;

    //账号状态
    public enum UserStatus {

        UNLOCKED(1L, "开启"),
        LOCKED(2L, "锁定");

        public Long code;
        public String desc;

        UserStatus(Long code, String desc) {
            this.code = code;
            this.desc = desc;
        }
    }

    //年假状态
    public enum AnnualLeaveStatus {

        AVAIALBLE_ANNUAL(1L, "可用"),
        CANCEL_ANNUAL(2L, "作废");

        public Long code;
        public String desc;

        AnnualLeaveStatus(Long code, String desc) {
            this.code = code;
            this.desc = desc;
        }
    }

    //假单状态
    public enum LeaveRecordStatus {

        UN_TAKE_EFFECT(1L, "未生效"),
        TAKE_EFFECT(2L, "已生效");

        public Long code;
        public String desc;

        LeaveRecordStatus(Long code, String desc) {
            this.code = code;
            this.desc = desc;
        }
    }

    //调班状态
    public enum ChangeRecordStatus {

        UN_TAKE_EFFECT(1L, "未生效"),
        TAKE_EFFECT(2L, "已生效");

        public Long code;
        public String desc;

        ChangeRecordStatus(Long code, String desc) {
            this.code = code;
            this.desc = desc;
        }
    }

    //确认状态
    public enum ConfirmStatus {

        UN_SEND(1L, "未下发"),
        SEND(2L, "已下发"),
        CONFIRM(3L, "已确认");


        public Long code;
        public String desc;

        ConfirmStatus(Long code, String desc) {
            this.code = code;
            this.desc = desc;
        }
    }

    //App升级状态
    public enum AppUpdateStatus {

        COMPEL(2L, "强制升级"),
        UN_COMPEL(1L, "不强制升级"),
        ERROR_OS(3L, "系统版本不匹配");


        public Long code;
        public String desc;

        AppUpdateStatus(Long code, String desc) {
            this.code = code;
            this.desc = desc;
        }
    }

    //审批状态
    public enum ApprovalStatus {

        UN_APPROVAL(1L, "未审批"),
        AGREE(2L, "同意"),
        REFUSE(3L, "拒绝"),
        CANCEL(4L, "已撤销");

        public Long code;
        public String desc;

        ApprovalStatus(Long code, String desc) {
            this.code = code;
            this.desc = desc;
        }
    }

    //信息类型
    public enum MsgType {

        OTHER(1L, "其他","",""),
        ATTENDANCE(2L, "考勤","考勤确认","有一份考勤信息需确认"),
        TEAM(3L, "排班","排班确认","有一份排班信息需确认"),
        LEAVE(4L, "请假","请假信息","有一份请假信息"),
        APPROVAL(5L, "审批","请假审批","有一份请假单待审批"),
        RANDOM(6L, "抽查","考勤抽查","有一个考勤抽查待验证");


        public Long code;
        public String desc;
        public String title;
        public String text;

        MsgType(Long code, String desc,String title,String text) {
            this.code = code;
            this.desc = desc;
            this.title = title;
            this.text = text;
        }
    }

    //随机打卡考勤状态
    public enum RandomCheckStatus {

        UNCHECKED(1L, "未打卡"),
        NORMAL(2L, "正常"),
        TIME_OUT(3L, "超时"),
        DISTANCE_OUT(4L, "超距");


        public Long code;
        public String desc;

        RandomCheckStatus(Long code, String desc) {
            this.code = code;
            this.desc = desc;
        }
    }

    //上下班打卡状态
    public enum CheckDutyStatus {

        UNCHECKED(2L, "未打卡"),
        NORMAL(1L, "正常"),
        ERROR(3L, "异常/早退/迟到");


        public Long code;
        public String desc;

        CheckDutyStatus(Long code, String desc) {
            this.code = code;
            this.desc = desc;
        }
    }


    //考勤状态
    public enum AttendanceStatus {
        NORMAL(1L, "正常"),
        ERROR(2L, "异常"),
        LEAVE(3L, "请假");


        public Long code;
        public String desc;

        AttendanceStatus(Long code, String desc) {
            this.code = code;
            this.desc = desc;
        }
    }

    //排班类型
    public enum ShiftType {

        NORMAL(1L, "正常"),
        ADD(2L, "加班"),
        CHANGE(3L, "调班");


        public Long code;
        public String desc;

        ShiftType(Long code, String desc) {
            this.code = code;
            this.desc = desc;
        }
    }

    //打卡类型
    public enum DutyType {

        ON_DUTY(1L, "上班"),
        OFF_DUTY(2L, "下班");

        public Long code;
        public String desc;

        DutyType(Long code, String desc) {
            this.code = code;
            this.desc = desc;
        }
    }


    //请假类型
    public enum LeaveType {

        ANNUAL(1L, "年假");

        public Long code;
        public String desc;

        LeaveType(Long code, String desc) {
            this.code = code;
            this.desc = desc;
        }
    }

    //手机OS类型
    public enum OsType {

        IOS(2L, "ios"),
        ANDROID(1L, "Android");

        public Long code;
        public String desc;

        OsType(Long code, String desc) {
            this.code = code;
            this.desc = desc;
        }
    }

    //信息发送状态
    public enum MsgStatus {

        UNCONFIRM(0L,"待确认"),
        UNSEND(1L, "未发送"),
        SEND(2L, "已发送"),
        CANCEL(3L, "作废"),
        CONFIRM(4L, "已确认");

        public Long code;
        public String desc;

        MsgStatus(Long code, String desc) {
            this.code = code;
            this.desc = desc;
        }
    }

    //信息发送结果
    public enum MsgResult {

        SUCCESSED(1L, "成功"),
        FAILED(2L, "失败");

        public Long code;
        public String desc;

        MsgResult(Long code, String desc) {
            this.code = code;
            this.desc = desc;
        }
    }

    public enum TemplateEnum {
        USER_IMPORT("user", "人事导入模板.xlsx"),
        ANNUAL_IMPORT("annual", "年假导入模板.xlsx"),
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
