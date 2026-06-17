package com.chinaunicom.ams.entity;

import com.chinaunicom.ams.common.page.PageModel;
import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Table(name = "TB_USER_INFO")
public class UserInfo extends PageModel implements Serializable {

    @Id
    @Column(name = "ID")
//    @GeneratedValue(strategy = GenerationType.IDENTITY, generator = "select SEQ_USER_ID.nextval from dual")
    private Long id;

    @Column(name = "HR_NO")
    private String hrNo;

    @Column(name = "LOGIN_NO")
    private String userNo;

    @Column(name = "PASSWORD")
    private String password;

    @Column(name = "NAME")
    private String userName;

    @Column(name = "PHONE")
    private String phone;

    @Column(name = "ID_CARD")
    private String idCard;

    @Column(name = "AGE")
    private Long age;

    @Column(name = "SEX")
    private String sex;

    @Column(name = "HR_LEVEL")
    private String hrLevel;

    @Column(name = "GROUP_ID")
    private Long groupId;

    @Column(name = "STATUS")
    private Long status;

    @Column(name = "CREATE_USER_ID")
    private Long createdBy;

    @Column(name = "CREATE_DATE")
    private LocalDateTime createdDate;

    private static final long serialVersionUID = 1L;

}