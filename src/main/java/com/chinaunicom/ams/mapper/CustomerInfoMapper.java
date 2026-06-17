package com.chinaunicom.ams.mapper;

import com.chinaunicom.ams.common.page.IPageInfo;
import com.chinaunicom.ams.entity.CustomerInfo;
import com.chinaunicom.ams.model.CustomerModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;

@Repository
public interface CustomerInfoMapper extends BaseMapper<CustomerInfo> {

    IPageInfo<CustomerModel> selectByCondition(@Param("customer") CustomerInfo customerInfo);

    IPageInfo<CustomerModel> listCustomerInfo(@Param("customer") CustomerModel customerModel);

    List<CustomerInfo> selectByGroupId(@Param("groupId")Long groupId);
}