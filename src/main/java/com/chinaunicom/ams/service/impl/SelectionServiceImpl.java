package com.chinaunicom.ams.service.impl;

import com.chinaunicom.ams.common.constant.Constants;
import com.chinaunicom.ams.common.result.ComResult;
import com.chinaunicom.ams.common.util.JwtTokenUtil;
import com.chinaunicom.ams.dto.CustomerDto;
import com.chinaunicom.ams.dto.StationDto;
import com.chinaunicom.ams.dto.TeamDto;
import com.chinaunicom.ams.entity.CustomerInfo;
import com.chinaunicom.ams.entity.GroupInfo;
import com.chinaunicom.ams.entity.StationInfo;
import com.chinaunicom.ams.entity.TeamInfo;
import com.chinaunicom.ams.mapper.*;
import com.chinaunicom.ams.model.MenuModel;
import com.chinaunicom.ams.service.SelectionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Slf4j
@Service
public class SelectionServiceImpl implements SelectionService {

    @Autowired
    private GroupLevelInfoMapper groupLevelInfoMapper;

    @Autowired
    private LeaveTypeInfoMapper leaveTypeInfoMapper;

    @Autowired
    private HrLevelInfoMapper hrLevelInfoMapper;

    @Autowired
    private GroupInfoMapper groupInfoMapper;

    @Autowired
    private CustomerInfoMapper customerInfoMapper;

    @Autowired
    private StationInfoMapper stationInfoMapper;

    @Autowired
    private TeamInfoMapper teamInfoMapper;

    @Override
    public ComResult queryGroupLevel() {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        result.setData(groupLevelInfoMapper.selectLevelName());
        return result;
    }

    @Override
    public ComResult queryLeaveType() {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        result.setData(leaveTypeInfoMapper.selectAll());
        return result;
    }

    @Override
    public ComResult queryGroupInfo() {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();

        List<MenuModel> list = new ArrayList<>();
        for (GroupInfo groupInfo : groupInfoMapper.selectInfo(JwtTokenUtil.getGlobalGroupId())){
            MenuModel menu = new MenuModel();
            menu.setId(groupInfo.getId());
            menu.setDesc(groupInfo.getGroupName());
            list.add(menu);
        }
        result.setData(list);
        return result;
    }

    @Override
    public ComResult queryHrLeaveType() {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        result.setData(hrLevelInfoMapper.selectAll());
        return result;
    }

    @Override
    public ComResult queryTeamConfirmStatus() {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        List<MenuModel> list = new ArrayList<>();

        MenuModel menuModel1 = new MenuModel();
        menuModel1.setId(Constants.ConfirmStatus.UN_SEND.code);
        menuModel1.setDesc(Constants.ConfirmStatus.UN_SEND.desc);
        list.add(menuModel1);

        MenuModel menuModel2 = new MenuModel();
        menuModel2.setId(Constants.ConfirmStatus.SEND.code);
        menuModel2.setDesc(Constants.ConfirmStatus.SEND.desc);
        list.add(menuModel2);

        MenuModel menuModel3 = new MenuModel();
        menuModel3.setId(Constants.ConfirmStatus.CONFIRM.code);
        menuModel3.setDesc(Constants.ConfirmStatus.CONFIRM.desc);
        list.add(menuModel3);

        result.setData(list);

        return result;
    }

    @Override
    public ComResult queryAttendanceConfirmStatus() {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        List<MenuModel> list = new ArrayList<>();

        MenuModel menuModel1 = new MenuModel();
        menuModel1.setId(Constants.ConfirmStatus.UN_SEND.code);
        menuModel1.setDesc(Constants.ConfirmStatus.UN_SEND.desc);
        list.add(menuModel1);

        MenuModel menuModel2 = new MenuModel();
        menuModel2.setId(Constants.ConfirmStatus.SEND.code);
        menuModel2.setDesc(Constants.ConfirmStatus.SEND.desc);
        list.add(menuModel2);

        MenuModel menuModel3 = new MenuModel();
        menuModel3.setId(Constants.ConfirmStatus.CONFIRM.code);
        menuModel3.setDesc(Constants.ConfirmStatus.CONFIRM.desc);
        list.add(menuModel3);

        result.setData(list);

        return result;
    }

    @Override
    public ComResult queryAttendanceRecordType() {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        List<MenuModel> list = new ArrayList<>();

        MenuModel menuModel1 = new MenuModel();
        menuModel1.setId(Constants.ShiftType.NORMAL.code);
        menuModel1.setDesc(Constants.ShiftType.NORMAL.desc);
        list.add(menuModel1);

        MenuModel menuModel2 = new MenuModel();
        menuModel2.setId(Constants.ShiftType.ADD.code);
        menuModel2.setDesc(Constants.ShiftType.ADD.desc);
        list.add(menuModel2);

        MenuModel menuModel3 = new MenuModel();
        menuModel3.setId(Constants.ShiftType.CHANGE.code);
        menuModel3.setDesc(Constants.ShiftType.CHANGE.desc);
        list.add(menuModel3);

        result.setData(list);

        return result;
    }

    @Override
    public ComResult queryCustomer(CustomerDto customerDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        List<MenuModel> list = new ArrayList<>();
        for (CustomerInfo customer : customerInfoMapper.selectByGroupId(customerDto.getGroupId())){
            MenuModel menu = new MenuModel();
            menu.setId(customer.getId());
            menu.setDesc(customer.getCustomerName());
            list.add(menu);
        }
        result.setData(list);
        return result;
    }

    @Override
    public ComResult queryStation(StationDto stationDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        List<MenuModel> list = new ArrayList<>();
        for (StationInfo stationInfo : stationInfoMapper.selectByCustomerId(stationDto.getCustomerId())){
            MenuModel menu = new MenuModel();
            menu.setId(stationInfo.getId());
            menu.setDesc(stationInfo.getStationName());
            list.add(menu);
        }
        result.setData(list);
        return result;
    }

    @Override
    public ComResult queryTeam(TeamDto teamDto) {
        ComResult<Object> result = ComResult.builder().success(true).message("查询成功!").build();
        List<MenuModel> list = new ArrayList<>();
        for (TeamInfo teamInfo : teamInfoMapper.selectByStationId(teamDto.getStationId())){
            MenuModel menu = new MenuModel();
            menu.setId(teamInfo.getId());
            menu.setDesc(teamInfo.getTeamName());
            list.add(menu);
        }
        result.setData(list);
        return result;
    }


}
