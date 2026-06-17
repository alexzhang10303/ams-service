package com.chinaunicom.ams.service.impl;

import com.chinaunicom.ams.common.constant.DatetimePattern;
import com.chinaunicom.ams.common.page.IPageInfo;
import com.chinaunicom.ams.common.poi.EasyPoiUtils;
import com.chinaunicom.ams.common.util.DateUtil;
import com.chinaunicom.ams.common.util.JwtTokenUtil;
import com.chinaunicom.ams.common.util.StringUtils;
import com.chinaunicom.ams.dto.UserDto;
import com.chinaunicom.ams.entity.RandomRecordInfo;
import com.chinaunicom.ams.mapper.AttendanceRecordInfoMapper;
import com.chinaunicom.ams.mapper.RandomRecordInfoMapper;
import com.chinaunicom.ams.mapper.UserInfoMapper;
import com.chinaunicom.ams.model.*;
import com.chinaunicom.ams.service.ExcelService;
import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class ExcelServiceImpl implements ExcelService {
    @Autowired
    private RandomRecordInfoMapper randomRecordInfoMapper;

    @Autowired
    private AttendanceRecordInfoMapper attendanceRecordInfoMapper;

    @Autowired
    private UserInfoMapper userInfoMapper;

    /**
     * 导出随机报表
     *
     * @param response
     * @return
     */
    @Override
    public void exportRandom(UserDto userDto, HttpServletResponse response) throws IOException {
        UserModel userModel = new UserModel();
        userModel.setStartDate(userDto.getStartDate());
        userModel.setEndDate(userDto.getEndDate());
        userModel.setGroupId(userDto.getGroupId());
        List<RandomRecordModel> list = randomRecordInfoMapper.randomStatistics(userModel, JwtTokenUtil.getGlobalGroupId());
        List<ExportRandomModel> randomList = new ArrayList<ExportRandomModel>();
        if (list.size() > 0) {
            for (RandomRecordModel model : list) {
                ExportRandomModel exportRandomModel = new ExportRandomModel();
                exportRandomModel.setGroupName(model.getGroupName());
                exportRandomModel.setHrNo(model.getHrNo());
                exportRandomModel.setUserName(model.getUserName());
                exportRandomModel.setStationName(model.getStationName());
                exportRandomModel.setCheckTime(StringUtils.parseLocalDateTimeToStr(model.getCheckTime()));
                exportRandomModel.setRecordTime(StringUtils.parseLocalDateTimeToStr(model.getRecordTime()));
                exportRandomModel.setStatus(model.getRandomStatus());
                randomList.add(exportRandomModel);
            }
        }
        EasyPoiUtils.exportExcel(randomList, "", "随机考勤报表", ExportRandomModel.class, "随机考勤报表", response);
    }

    /**
     * 导出打卡情况报表
     *
     * @param response
     * @return
     */
    @Override
    public void exportStation(UserDto userDto, HttpServletResponse response) throws IOException {
        List<AttendanceRecordModel> list = attendanceRecordInfoMapper.stationExcelQuery(userDto, userDto.getGroupId() );
        List<ExportStationModel> stationList = new ArrayList<ExportStationModel>();
        if (list.size() > 0) {
            for (AttendanceRecordModel model : list) {
                ExportStationModel exportStationModel = new ExportStationModel();
                exportStationModel.setHrNo(model.getHrNo());
                exportStationModel.setUserName(model.getUserName());
                exportStationModel.setTeamDate(model.getTeamDateStr());
                exportStationModel.setGroupName(model.getGroupName());
                exportStationModel.setCustomerName(model.getCustomerName());
                exportStationModel.setStationName(model.getStationName());
                exportStationModel.setTeamName(model.getTeamName());
                exportStationModel.setTeamNameStr(model.getTeamNameStr());
                exportStationModel.setStatus(model.getAttendanceStatus());
                exportStationModel.setOnDutyTime(StringUtils.parseLocalDateTimeToStr(model.getOnDutyTime()));
                exportStationModel.setOffDutyTime(StringUtils.parseLocalDateTimeToStr(model.getOffDutyTime()));
                exportStationModel.setHours(model.getRealHours());
                exportStationModel.setType(model.getRecordTypeDesc());
                stationList.add(exportStationModel);
            }
        }

        EasyPoiUtils.exportExcel(stationList, "", "打卡情况报表", ExportStationModel.class, "打卡情况报表", response);

    }

    /**
     * 导出月度考勤报表
     *
     * @param response
     * @return
     */
    @Override
    public void exportAttendanceOfMonth(UserDto userDto, HttpServletResponse response) throws IOException {
        UserModel user = new UserModel();
        user.setGroupId(userDto.getGroupId());
        user.setHrNo(userDto.getHrNo());
        user.setUserName(userDto.getUserName());
        user.setStartDate(userDto.getStartDate());
        user.setEndDate(userDto.getEndDate());
        user.setUserGroupId(JwtTokenUtil.getGlobalGroupId());
        List<UserModel> list = userInfoMapper.onDutyStatistics(user).getList();
        List<ExportAttMonthModel> monthList = new ArrayList<ExportAttMonthModel>();
        if (list.size() > 0) {
            for (UserModel model : list) {
                ExportAttMonthModel exportAttMonthModel = new ExportAttMonthModel();
                exportAttMonthModel.setGroupName(model.getGroupName());
                exportAttMonthModel.setHrNo(model.getHrNo());
                exportAttMonthModel.setUserName(model.getUserName());
                exportAttMonthModel.setAttendanceCount(model.getAttendanceCount());
                exportAttMonthModel.setOnDutyCount(model.getOnDutyCount());
                exportAttMonthModel.setOffDutyCount(model.getOffDutyCount());
                exportAttMonthModel.setHours(model.getHours());
                exportAttMonthModel.setRealHours(model.getRealHours());
                monthList.add(exportAttMonthModel);
            }
        }

        EasyPoiUtils.exportExcel(monthList, "", "月度考勤报表", ExportAttMonthModel.class, "月度考勤报表", response);

    }

    /**
     * 导出月度请假报表
     *
     * @param response
     * @return
     */
    @Override
    public void exportLeaveMonth(UserDto userDto, HttpServletResponse response) throws IOException {
        UserModel user = new UserModel();
        user.setStartDate(userDto.getStartDate());
        user.setEndDate(userDto.getEndDate());
        List<UserModel> groupList = userInfoMapper.selectGroupInfo(JwtTokenUtil.getGlobalUserId());
        List<UserModel> leaveList = userInfoMapper.selectMonthLeaveInfo(user, JwtTokenUtil.getGlobalGroupId());
        List<UserModel> userLeaveList = userInfoMapper.selectUserLeaveInfo(user, JwtTokenUtil.getGlobalGroupId());
        List<UserModel> list = packetList(groupList, leaveList);
        List<UserModel> resultList = packetUserList(list, userLeaveList);
        List<ExportLeaveModel> monthList = new ArrayList<ExportLeaveModel>();
        if (list.size() > 0) {
            for (UserModel model : resultList) {
                ExportLeaveModel exportLeaveModel = new ExportLeaveModel();
                exportLeaveModel.setGroupName(model.getGroupName());
                exportLeaveModel.setUserCount(model.getUserCount());
                exportLeaveModel.setHours(model.getHours());
                exportLeaveModel.setRealHours(model.getRealHours());
                exportLeaveModel.setLeaveHoursTotal(model.getLeaveHoursTotal());
                exportLeaveModel.setHrNo(model.getHrNo());
                exportLeaveModel.setUserName(model.getUserName());
                exportLeaveModel.setLeaveHours(model.getLeaveHours());
                monthList.add(exportLeaveModel);
            }
        }

        EasyPoiUtils.exportExcel(monthList, "", "月度请假报表", ExportLeaveModel.class, "月度请假报表", response);
    }

    @Override
    public void exportTeamReport(UserDto userDto, HttpServletResponse response) throws IOException {
        UserModel userModel = new UserModel();
        userModel.setQueryDate(userDto.getQueryDate());
        userModel.setUserName(userDto.getUserName());
        userModel.setUserGroupId(userDto.getGroupId());
        List<ExportAttendanceTeamModel> list = attendanceRecordInfoMapper.selectAttendanceTeamReport(userModel);
        EasyPoiUtils.exportExcel(list, "", "月度排班情况报表", ExportAttendanceTeamModel.class, "月度排班情况报表", response);
    }

    @Override
    public void exportAttendanceReport(UserDto userDto, HttpServletResponse response) throws IOException {
        UserModel userModel = new UserModel();
        userModel.setStartDate(userDto.getStartDate());
        userModel.setEndDate(userDto.getEndDate());
        userModel.setUserName(userDto.getUserName());
        userModel.setUserGroupId(JwtTokenUtil.getGlobalGroupId());
        List<UserModel> list = userInfoMapper.selectAttendanceReport(userModel);
        List<ExportAttendanceReportModel> monthList = new ArrayList<ExportAttendanceReportModel>();
        if (list.size() > 0) {
            for (UserModel model : list) {
                ExportAttendanceReportModel reportModel = new ExportAttendanceReportModel();
                reportModel.setHrNo(model.getHrNo());
                reportModel.setUserName(model.getUserName());
                reportModel.setMonth(model.getReportDate());
                reportModel.setGroupName(model.getGroupName());
                reportModel.setCustomerName(model.getCustomerName());
                reportModel.setStationName(model.getStationName());
                reportModel.setTeamHours(model.getHours());
                reportModel.setRealHours(model.getRealHours());
                reportModel.setOverHours(model.getOverTimeHours());

                monthList.add(reportModel);
            }
        }

        EasyPoiUtils.exportExcel(monthList, "", "出勤报表", ExportAttendanceReportModel.class, "出勤报表", response);

    }

    private List<UserModel> packetUserList(List<UserModel> list, List<UserModel> userList) {
        List<UserModel> resultList = new ArrayList<UserModel>();
        if (userList.size() > 0) {
            int index = 0;
            for (UserModel model : list) {
                for (UserModel userModel : userList) {
                    if (userModel.getGroupId() != null) {
                        if (userModel.getGroupId().equals(model.getGroupId())) {
                            UserModel resultModel = new UserModel();
                            resultModel.setUserCount(model.getUserCount());
                            resultModel.setGroupName(model.getGroupName());
                            resultModel.setHours(model.getHours());
                            resultModel.setRealHours(model.getRealHours());
                            resultModel.setLeaveHoursTotal(model.getLeaveHoursTotal());
                            resultModel.setHrNo(userModel.getHrNo());
                            resultModel.setUserName(userModel.getUserName());
                            resultModel.setLeaveHours(userModel.getLeaveHours());
                            resultList.add(resultModel);
                            index++;
                        }
                    }
                }
                if (index == 0) {
                    resultList.add(model);
                } else {
                    index = 0;
                }
            }
        }
        return resultList;
    }

    private List<UserModel> packetList(List<UserModel> group, List<UserModel> leave) {
        if (leave.size() > 0) {
            for (UserModel gModel : group) {
                for (UserModel lModel : leave) {
                    if (lModel.getGroupId() != null) {
                        if (lModel.getGroupId().equals(gModel.getGroupId())) {
                            gModel.setHours(lModel.getHours());
                            gModel.setRealHours(lModel.getRealHours());
                            gModel.setLeaveHoursTotal(lModel.getLeaveHoursTotal());
                        }
                    }
                }
            }
        }
        return group;
    }
}
