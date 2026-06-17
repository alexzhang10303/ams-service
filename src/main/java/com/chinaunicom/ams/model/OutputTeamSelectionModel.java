package com.chinaunicom.ams.model;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class OutputTeamSelectionModel {

    private Map<String, List<String>> teamMap;

    private List<String> fatherMenu;

    private List<String> customerMenu;

}
