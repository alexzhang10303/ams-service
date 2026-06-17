package com.chinaunicom.ams.service.impl;

import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.common.util.JwtTokenUtil;
import com.chinaunicom.ams.mapper.UserInfoMapper;
import com.chinaunicom.ams.model.*;
import com.chinaunicom.ams.service.BigScreenService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.*;

@Slf4j
@Service
public class BigScreenServiceImpl implements BigScreenService {
    @Autowired
    private UserInfoMapper userInfoMapper;

    @Override
    public ComResult bigScreenStatistics() {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        BigScreenModel model = new BigScreenModel();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat formatterTime = new SimpleDateFormat("HH:mm:ss");
        model.setDateStr(formatter.format(new Date()));
        model.setTimeStr(formatterTime.format(new Date()));
        model.setGroupId(JwtTokenUtil.getGlobalGroupId());

        BigScreenModel retModel = new BigScreenModel();
        //retModel.setLeaveCount(userInfoMapper.selectLeaveCount(model));
        //retModel.setOverTimeCount(userInfoMapper.selectOverTimeCount(model));
        //retModel.setDisDutyCount(userInfoMapper.selectRealTimeOnGuardCount(model));
        //retModel.setTotalCount(userInfoMapper.selectOnGuardCustomerCount(model));

        retModel.setTeamCount(userInfoMapper.selectTotalAttendanceUserCount(model));
        retModel.setOnDutyCount(userInfoMapper.selectOnDutyCount(model));
        retModel.setDisDutyCount(userInfoMapper.selectDisDutyCount(model));
        retModel.setTotalCount(retModel.getOnDutyCount() + retModel.getDisDutyCount());

        retModel.setUserDepartJobList(userInfoMapper.selectDepartUsers(JwtTokenUtil.getGlobalGroupId()));
        List<BigScreenCustomerModel> stationDetailList = userInfoMapper.selectBigScreenStationDetail(model);
        List<StationUserModel> userList = userInfoMapper.selectUserForStation(model);
        packageList(retModel, stationDetailList, userList);

        result.setData(retModel);
        return result;
    }

    private void packageList(BigScreenModel resultMap, List<BigScreenCustomerModel> stationList, List<StationUserModel> userList) {

        Map<Long, CustomerModel> customerMap = new HashMap<>();
        Map<Long, StationInfoModel> stationMap = new HashMap<>();

        for (BigScreenCustomerModel model : stationList) {

            //汇总customer信息
            if (customerMap.containsKey(model.getCustomerId())) {
                customerMap.get(model.getCustomerId()).setOnGuardCount(customerMap.get(model.getCustomerId()).getOnGuardCount() + model.getStationCount());
            } else {
                CustomerModel customerModel = new CustomerModel();
                customerModel.setId(model.getCustomerId());
                customerModel.setCustomerName(model.getCustomerName());
                customerModel.setOnGuardCount(model.getStationCount());
                customerModel.setLatitude(model.getCustomerLatitude());
                customerModel.setLongitude(model.getLongitude());

                customerMap.put(model.getCustomerId(), customerModel);
            }

            //汇总station信息
            if (stationMap.containsKey(model.getStationId())) {
                stationMap.get(model.getStationId()).setOnGuardCount(stationMap.get(model.getStationId()).getOnGuardCount() + model.getStationCount());
            } else {
                StationInfoModel stationModel = new StationInfoModel();
                List<StationUserModel> stationUserList = new ArrayList<>();

                //添加station人员信息
                for (StationUserModel user : userList) {
                    if (user.getStationId().equals(model.getStationId())) {
                        stationUserList.add(user);
                    }
                }

                stationModel.setId(model.getStationId());
                stationModel.setStationName(model.getStationName());
                stationModel.setLatitude(model.getLatitude());
                stationModel.setLongitude(model.getLongitude());
                stationModel.setCustomerId(model.getCustomerId());
                stationModel.setCustomerName(model.getCustomerName());
                stationModel.setOnGuardCount(model.getStationCount());
                stationModel.setUserList(stationUserList);

                stationMap.put(model.getStationId(), stationModel);
            }
        }

        //map转list
        resultMap.setCustomerStatList(new ArrayList<>(customerMap.values()));
        resultMap.setStationStatList(new ArrayList<>(stationMap.values()));

        resultMap.setCustomerCount((long) resultMap.getCustomerStatList().size());
        resultMap.setStationCount((long) resultMap.getStationStatList().size());
    }

}
