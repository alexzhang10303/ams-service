package com.chinaunicom.ams.entity;

import com.chinaunicom.ams.common.page.PageModel;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import javax.persistence.*;
@Data
@Table(name = "tb_user_msg_info")
public class UserMsgInfo extends PageModel implements Serializable {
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
     * 消息类型：1-其他，2-考勤确认，3-排班确认，4-请假通知,5-请假审批
     */
    @Column(name = "MSG_TYPE")
    private Long msgType;

    /**
     * 信息标题
     */
    @Column(name = "TITLE")
    private String title;

    /**
     * 信息内容
     */
    @Column(name = "TEXT")
    private String text;

    /**
     * 关联信息（考勤批次号，排班批次号,假单ID）
     */
    @Column(name = "RELATED")
    private String related;

    /**
     * 创建时间
     */
    @Column(name = "CREATE_DATE")
    private LocalDateTime createDate;

    /**
     * 创建用户ID
     */
    @Column(name = "CREATE_USER_ID")
    private Long createUserId;

    /**
     * 状态：1-未发送，2-已发送，3-作废
     */
    @Column(name = "STATUS")
    private Long status;

    /**
     * 发送时间
     */
    @Column(name = "SEND_DATE")
    private LocalDateTime sendDate;

    /**
     * 发送结果：1-成功，2-失败
     */
    @Column(name = "SEND_RESULT")
    private Long sendResult;


    private static final long serialVersionUID = 1L;

}