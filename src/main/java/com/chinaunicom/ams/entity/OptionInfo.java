package com.chinaunicom.ams.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

@Data
@Table(name = "TB_OPTION_INFO")
public class OptionInfo implements Serializable {
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "LEVEL_STEP")
    private Integer levelStep;

    @Column(name = "DETAIL")
    private String detail;

    @Column(name = "URL")
    private String url;

    @Column(name = "PARENT_LEVEL_ID")
    private Integer parentLevelId;

    @Column(name = "HIDE")
    private Integer hide;

    @Column(name = "ICON")
    private String icon;

    @Column(name = "COMPONENT")
    private String component;

    @Column(name = "CODE")
    private String code;

    private static final long serialVersionUID = 1L;

}