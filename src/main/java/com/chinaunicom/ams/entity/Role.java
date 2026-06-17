package com.chinaunicom.ams.entity;

import com.chinaunicom.ams.common.page.PageModel;
import lombok.Data;

import java.io.Serializable;
import javax.persistence.*;

@Data
@Table(name = "tb_role")
public class Role extends PageModel implements Serializable {
    /**
     * 主键
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * 角色类型
     */
    @Column(name = "role_name")
    private String roleName;

    private static final long serialVersionUID = 1L;
}