package com.chinaunicom.ams.model;

import lombok.Data;

import java.util.List;

@Data
public class RoleOptionModel {
    private Integer roleId;
    private List<Integer> optionIdList;
}
