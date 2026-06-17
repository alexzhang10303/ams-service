package com.chinaunicom.ams.mapper;

import com.chinaunicom.ams.common.page.IPageInfo;
import com.chinaunicom.ams.entity.TeamInfo;
import com.chinaunicom.ams.model.AttendanceRecordModel;
import com.chinaunicom.ams.model.CustomerModel;
import com.chinaunicom.ams.model.TeamInfoModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;

@Repository
public interface TeamInfoMapper extends BaseMapper<TeamInfo> {
    //批量导入前验证导入数据同时获取班次ID
    List<TeamInfoModel> selectTeamInfo(@Param("team") TeamInfoModel teamInfoModel);

    //获取班组列表信息
    IPageInfo<TeamInfoModel> listTeamInfo(@Param("team") TeamInfoModel teamInfoModel);

    //移除排班信息
    int deleteAttendanceInfo(@Param("attendance") AttendanceRecordModel attendanceRecordModel);

    //App查询班组信息
    IPageInfo<TeamInfoModel> selectByCondition(@Param("team") TeamInfoModel teamInfoModel);

    List<TeamInfo> selectByStationId(@Param("stationId") Long stationId);

    Long selectIsUsedByShift(@Param("teamId")Long teamId);
}