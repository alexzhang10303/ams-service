package com.chinaunicom.ams.service.impl;

import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.common.result.ResultCode;
import com.chinaunicom.ams.common.util.JwtTokenUtil;
import com.chinaunicom.ams.dto.StationDto;
import com.chinaunicom.ams.entity.StationInfo;
import com.chinaunicom.ams.mapper.StationInfoMapper;
import com.chinaunicom.ams.model.GroupInfoModel;
import com.chinaunicom.ams.model.StationInfoModel;
import com.chinaunicom.ams.service.StationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Slf4j
@Service
public class StationServiceImpl implements StationService {

    @Autowired
    private StationInfoMapper stationInfoMapper;

    @Override
    public ComResult addStationInfo(StationDto stationDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("新增成功!").build();
        StationInfo stationInfo = new StationInfo();
        stationInfo.setStationName(stationDto.getStationName());
        stationInfo.setCustomerId(stationDto.getCustomerId());
        stationInfo.setLatitude(new BigDecimal(stationDto.getLatitude()));
        stationInfo.setLongitude(new BigDecimal(stationDto.getLongitude()));
        stationInfo.setCreateDate(LocalDateTime.now());
        stationInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
        if (stationInfoMapper.insertSelective(stationInfo) <= 0) {
            //回滚事务
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();

            result.setSuccess(false);
            result.setCode(ResultCode.create_station_failed.code);
            result.setMessage(ResultCode.create_station_failed.message);
        }
        return result;
    }

    @Override
    public ComResult editStation(StationDto stationDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("编辑成功!").build();
        StationInfo stationInfo = new StationInfo();
        stationInfo.setId(stationDto.getId());
        stationInfo.setStationName(stationDto.getStationName());
        stationInfo.setCustomerId(stationDto.getCustomerId());
        stationInfo.setLatitude(new BigDecimal(stationDto.getLatitude()));
        stationInfo.setLongitude(new BigDecimal(stationDto.getLongitude()));
        stationInfo.setCreateDate(LocalDateTime.now());
        stationInfo.setCreateUserId(JwtTokenUtil.getGlobalUserId());
        if (stationInfoMapper.updateByPrimaryKeySelective(stationInfo) <= 0) {
            result.setSuccess(false);
            result.setCode(ResultCode.edit_station_failed.code);
            result.setMessage(ResultCode.edit_station_failed.message);
        }
        return result;
    }

    @Override
    public ComResult queryStationInfo(StationDto stationDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        StationInfo stationInfo = new StationInfo();
        stationInfo.setStationName(stationDto.getStationName());
        result.setData(stationInfoMapper.selectByCondition(stationInfo));
        return result;
    }

    @Override
    public ComResult listStationInfo(StationDto stationDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        StationInfoModel model = new StationInfoModel();
        model.setCustomerId(stationDto.getCustomerId());
        model.setStationName(stationDto.getStationName());
        model.setGroupId(JwtTokenUtil.getGlobalGroupId());
        model.setPage(stationDto.getCurrent());
        model.setPageSize(stationDto.getPageSize());
        result.setData(stationInfoMapper.listStationInfo(model));
        return result;
    }

    @Override
    public ComResult deleteStation(StationDto stationDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("删除成功!").build();
        if (stationInfoMapper.selectIsUsedByTeam(stationDto.getId()) > 0) {
            result.setSuccess(false);
            result.setCode(ResultCode.used_station_failed.code);
            result.setMessage(ResultCode.used_station_failed.message);
        }
        else if (stationInfoMapper.deleteByPrimaryKey(stationDto.getId()) != 1) {

            result.setSuccess(false);
            result.setCode(ResultCode.delete_station_failed.code);
            result.setMessage(ResultCode.delete_station_failed.message);
        }
        return result;
    }
}
