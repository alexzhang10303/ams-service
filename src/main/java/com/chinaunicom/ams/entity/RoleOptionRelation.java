package com.chinaunicom.ams.entity;

import lombok.Data;

import java.io.Serializable;
import javax.persistence.*;

@Data
@Table(name = "tb_role_option_relation")
public class RoleOptionRelation implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * 角色
     */
    @Column(name = "role_id")
    private Integer roleId;

    /**
     * 操作菜单
     */
    @Column(name = "option_id")
    private Integer optionId;

    private static final long serialVersionUID = 1L;

}