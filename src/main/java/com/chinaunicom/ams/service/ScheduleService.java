package com.chinaunicom.ams.service;

import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.dto.CustomerDto;


public interface ScheduleService {


    /**
     * 新增驻点信息
     * @param customerDto
     * @return
     */
    ComResult addCustomerInfo(CustomerDto customerDto);

    /**
     * 编辑驻点信息
     * @param customerDto
     * @return
     */
    ComResult editCustomer(CustomerDto customerDto);

    /**
     * 查询驻点信息
     * @param customerDto
     * @return
     */
    ComResult queryCustomerInfo(CustomerDto customerDto);
    /**
     * 查询驻点信息列表
     * @param customerDto
     * @return
     */
    ComResult listCustomerInfo(CustomerDto customerDto);

    /**
     * 删除驻点节点
     * @param customerDto
     * @return
     */
    ComResult deleteCustomer(CustomerDto customerDto);

    /**
     * 地图搜索驻点(客户)信息
     * @param customerDto
     * @return
     */
    ComResult queryMapInfo(CustomerDto customerDto);

}
