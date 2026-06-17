package com.chinaunicom.ams.entity;

import lombok.Data;

import java.io.Serializable;
import javax.persistence.*;
@Data
@Table(name = "tb_leave_type_info")
public class LeaveTypeInfo implements Serializable {
    /**
     * 主键ID
     */
    @Column(name = "ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 假别
     */
    @Column(name = "LEAVE_TYPE")
    private String leaveType;

    private static final long serialVersionUID = 1L;


}