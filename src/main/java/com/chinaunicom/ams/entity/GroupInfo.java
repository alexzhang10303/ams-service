package com.chinaunicom.ams.entity;

import com.chinaunicom.ams.common.page.PageModel;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import javax.persistence.*;

@Data
@Table(name = "TB_GROUP_INFO")
public class GroupInfo extends PageModel implements Serializable {
    /**
     * 主键ID
     */
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 组织名称
     */
    @Column(name = "GROUP_NAME")
    private String groupName;

    /**
     * 组织代码
     */
    @Column(name = "GROUP_CODE")
    private String groupCode;

    /**
     * 组织层级
     */
    @Column(name = "GROUP_LEVEL")
    private String groupLevel;

    /**
     * 上级组织ID
     */
    @Column(name = "UPPER_GROUP_ID")
    private Long upperGroupId;

    /**
     * 是否审批节点
     * 1-非审批节点
     * 2-审批节点
     */
    @Column(name = "IS_NEED_EXAMINE")
    private Long isNeedExamine;

    /**
     * 审批人ID-仅审批节点需要设置，非审批节点为0
     */
    @Column(name = "EXAMINE_USER_ID")
    private Long examineUserId;

    /**
     * 创建时间
     */
    @Column(name = "CREATE_DATE")
    private LocalDateTime createDate;

    /**
     * 创建人ID
     */
    @Column(name = "CREATE_USER_ID")
    private Long createUserId;

    private static final long serialVersionUID = 1L;


}