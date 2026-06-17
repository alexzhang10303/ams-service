package com.chinaunicom.ams.mapper;

import com.chinaunicom.ams.common.page.IPageInfo;
import com.chinaunicom.ams.entity.CustomerInfo;
import com.chinaunicom.ams.entity.StationInfo;
import com.chinaunicom.ams.model.CustomerModel;
import com.chinaunicom.ams.model.StationInfoModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;

@Repository
public interface StationInfoMapper extends BaseMapper<StationInfo> {

    IPageInfo<StationInfoModel> selectByCondition(@Param("station") StationInfo stationInfo);

    IPageInfo<StationInfoModel> listStationInfo(@Param("stationModel")StationInfoModel model);

    List<StationInfo> selectByCustomerId(@Param("customerId")Long customerId);

    Long selectIsUsedByTeam(@Param("id")Long id);
}