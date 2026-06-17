package com.chinaunicom.ams.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import javax.persistence.*;

@Table(name = "tb_group_info")
public class GroupInfo implements Serializable {
    /**
     * 主键ID
     */
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * 组织名称
     */
    @Column(name = "GROUP_NAME")
    private String groupName;

    /**
     * 组织层级
     */
    @Column(name = "GROUP_LEVEL")
    private String groupLevel;

    /**
     * 上级组织ID
     */
    @Column(name = "UPPER_GROUP_ID")
    private Integer upperGroupId;

    /**
     * 是否审批节点
1-非审批节点
2-审批节点
     */
    @Column(name = "IS_NEED_EXAMINE")
    private Integer isNeedExamine;

    /**
     * 审批人ID-仅审批节点需要设置，非审批节点为0
     */
    @Column(name = "EXAMINE_USER_ID")
    private Integer examineUserId;

    /**
     * 创建时间
     */
    @Column(name = "CREATE_DATE")
    private LocalDateTime createDate;

    /**
     * 创建人ID
     */
    @Column(name = "CREATE_USER_ID")
    private Integer createUserId;

    private static final long serialVersionUID = 1L;

    /**
     * 获取主键ID
     *
     * @return ID - 主键ID
     */
    public Integer getId() {
        return id;
    }

    /**
     * 设置主键ID
     *
     * @param id 主键ID
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * 获取组织名称
     *
     * @return GROUP_NAME - 组织名称
     */
    public String getGroupName() {
        return groupName;
    }

    /**
     * 设置组织名称
     *
     * @param groupName 组织名称
     */
    public void setGroupName(String groupName) {
        this.groupName = groupName == null ? null : groupName.trim();
    }

    /**
     * 获取组织层级
     *
     * @return GROUP_LEVEL - 组织层级
     */
    public String getGroupLevel() {
        return groupLevel;
    }

    /**
     * 设置组织层级
     *
     * @param groupLevel 组织层级
     */
    public void setGroupLevel(String groupLevel) {
        this.groupLevel = groupLevel == null ? null : groupLevel.trim();
    }

    /**
     * 获取上级组织ID
     *
     * @return UPPER_GROUP_ID - 上级组织ID
     */
    public Integer getUpperGroupId() {
        return upperGroupId;
    }

    /**
     * 设置上级组织ID
     *
     * @param upperGroupId 上级组织ID
     */
    public void setUpperGroupId(Integer upperGroupId) {
        this.upperGroupId = upperGroupId;
    }

    /**
     * 获取是否审批节点
1-非审批节点
2-审批节点
     *
     * @return IS_NEED_EXAMINE - 是否审批节点
1-非审批节点
2-审批节点
     */
    public Integer getIsNeedExamine() {
        return isNeedExamine;
    }

    /**
     * 设置是否审批节点
1-非审批节点
2-审批节点
     *
     * @param isNeedExamine 是否审批节点
1-非审批节点
2-审批节点
     */
    public void setIsNeedExamine(Integer isNeedExamine) {
        this.isNeedExamine = isNeedExamine;
    }

    /**
     * 获取审批人ID-仅审批节点需要设置，非审批节点为0
     *
     * @return EXAMINE_USER_ID - 审批人ID-仅审批节点需要设置，非审批节点为0
     */
    public Integer getExamineUserId() {
        return examineUserId;
    }

    /**
     * 设置审批人ID-仅审批节点需要设置，非审批节点为0
     *
     * @param examineUserId 审批人ID-仅审批节点需要设置，非审批节点为0
     */
    public void setExamineUserId(Integer examineUserId) {
        this.examineUserId = examineUserId;
    }

    /**
     * 获取创建时间
     *
     * @return CREATE_DATE - 创建时间
     */
    public LocalDateTime getCreateDate() {
        return createDate;
    }

    /**
     * 设置创建时间
     *
     * @param createDate 创建时间
     */
    public void setCreateDate(LocalDateTime createDate) {
        this.createDate = createDate;
    }

    /**
     * 获取创建人ID
     *
     * @return CREATE_USER_ID - 创建人ID
     */
    public Integer getCreateUserId() {
        return createUserId;
    }

    /**
     * 设置创建人ID
     *
     * @param createUserId 创建人ID
     */
    public void setCreateUserId(Integer createUserId) {
        this.createUserId = createUserId;
    }
}