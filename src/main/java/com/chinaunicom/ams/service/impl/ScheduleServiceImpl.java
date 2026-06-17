package com.chinaunicom.ams.service.impl;


import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.common.result.ResultCode;
import com.chinaunicom.ams.common.util.JwtTokenUtil;
import com.chinaunicom.ams.dto.CustomerDto;
import com.chinaunicom.ams.entity.CustomerInfo;
import com.chinaunicom.ams.mapper.CustomerInfoMapper;
import com.chinaunicom.ams.model.CustomerModel;
import com.chinaunicom.ams.service.ScheduleService;
import com.chinaunicom.ams.thirdpary.baidu.compose.BaiduMapCompose;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Slf4j
@Service
public class ScheduleServiceImpl implements ScheduleService {

    @Autowired
    private CustomerInfoMapper customerInfoMapper;

    @Autowired
    private BaiduMapCompose baiduMapCompose;


    @Override
    public ComResult addCustomerInfo(CustomerDto customerDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("新增成功!").build();
        CustomerInfo customerInfo = new CustomerInfo();
        customerInfo.setGroupId(customerDto.getGroupId());
        customerInfo.setCustomerName(customerDto.getCustomerName());
        customerInfo.setLatitude(new BigDecimal(customerDto.getLatitude()));
        customerInfo.setLongitude(new BigDecimal(customerDto.getLongitude()));
        customerInfo.setRemark(customerDto.getRemark());
        customerInfo.setCreateDate(LocalDateTime.now());
        customerInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
        if (customerInfoMapper.insertSelective(customerInfo) <= 0) {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

            result.setSuccess(false);
            result.setCode(ResultCode.create_customer_failed.code);
            result.setMessage(ResultCode.create_customer_failed.message);
        }
        return result;
    }

    @Override
    public ComResult editCustomer(CustomerDto customerDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("编辑成功!").build();
        CustomerInfo customerInfo = new CustomerInfo();
        customerInfo.setId(customerDto.getId());
        customerInfo.setGroupId(customerDto.getGroupId());
        customerInfo.setCustomerName(customerDto.getCustomerName());
        customerInfo.setLatitude(new BigDecimal(customerDto.getLatitude()));
        customerInfo.setLongitude(new BigDecimal(customerDto.getLongitude()));
        customerInfo.setRemark(customerDto.getRemark());
        customerInfo.setCreateDate(LocalDateTime.now());
        customerInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
        if (customerInfoMapper.updateByPrimaryKeySelective(customerInfo) <= 0) {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

            result.setSuccess(false);
            result.setCode(ResultCode.edit_customer_failed.code);
            result.setMessage(ResultCode.edit_customer_failed.message);
        }
        return result;
    }

    @Override
    public ComResult queryCustomerInfo(CustomerDto customerDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        CustomerInfo customerInfo = new CustomerInfo();
        customerInfo.setCustomerName(customerDto.getCustomerName());
        result.setData(customerInfoMapper.selectByCondition(customerInfo));
        return result;
    }

    @Override
    public ComResult listCustomerInfo(CustomerDto customerDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        CustomerModel model = new CustomerModel();
        model.setGroupId(customerDto.getGroupId());
        model.setCustomerName(customerDto.getCustomerName());
        model.setPage(customerDto.getCurrent());
        model.setPageSize(customerDto.getPageSize());
        model.setCurrentGroupId(JwtTokenUtil.getGlobalGroupId());
        result.setData(customerInfoMapper.listCustomerInfo(model));
        return result;
    }

    @Override
    public ComResult deleteCustomer(CustomerDto customerDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("编辑成功!").build();
        if (customerInfoMapper.deleteByPrimaryKey(customerDto.getId()) != 1) {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

            result.setSuccess(false);
            result.setCode(ResultCode.delete_customer_failed.code);
            result.setMessage(ResultCode.delete_customer_failed.message);
        }
        return result;
    }

    @Override
    public ComResult queryMapInfo(CustomerDto customerDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();

        result.setData(baiduMapCompose.mapSearch(customerDto.getQuery(),customerDto.getRegion()));

        return result;
    }
}
