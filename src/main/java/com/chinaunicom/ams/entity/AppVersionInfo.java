package com.chinaunicom.ams.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import javax.persistence.*;

@Data
@Table(name = "tb_app_version_info")
public class AppVersionInfo implements Serializable {
    /**
     * 主键ID
     */
    @Id
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * OS版本
     */
    @Column(name = "OS_TYPE")
    private Long osType;

    /**
     * 版本号
     */
    @Column(name = "VERSION")
    private String version;

    /**
     * 编译号
     */
    @Column(name = "BUILD")
    private Long build;

    /**
     * 升级路径url
     */
    @Column(name = "URL")
    private String url;

    /**
     * 创建时间
     */
    @Column(name = "CREATE_DATE")
    private LocalDateTime createDate;

    /**
     * 是否强制升级：1-非强制，2-强制
     */
    @Column(name = "IS_COMPEL_UPDATE")
    private Long isCompelUpdate;

    private static final long serialVersionUID = 1L;

}