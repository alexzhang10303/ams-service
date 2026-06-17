package com.chinaunicom.ams.service;

import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.CustomerDto;
import com.chinaunicom.ams.dto.StationDto;


public interface StationService {


    /**
     * 新增岗位信息
     * @param stationDto
     * @return
     */
    ComResult addStationInfo(StationDto stationDto);

    /**
     * 编辑岗位信息
     * @param stationDto
     * @return
     */
    ComResult editStation(StationDto stationDto);

    /**
     * 查询岗位信息
     * @param stationDto
     * @return
     */
    ComResult queryStationInfo(StationDto stationDto);

    /**
     * 查询岗位信息列表
     * @param stationDto
     * @return
     */
    ComResult listStationInfo(StationDto stationDto);

    /**
     * 删除岗位节点
     * @param stationDto
     * @return
     */
    ComResult deleteStation(StationDto stationDto);
}
