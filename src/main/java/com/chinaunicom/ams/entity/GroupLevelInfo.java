package com.chinaunicom.ams.entity;

import lombok.Data;

import java.io.Serializable;
import javax.persistence.*;
@Data
@Table(name = "tb_group_level")
public class GroupLevelInfo implements Serializable {
    /**
     * 主键ID
     */
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * 组织层级
     */
    @Column(name = "LEVEL")
    private String level;

    private static final long serialVersionUID = 1L;

}