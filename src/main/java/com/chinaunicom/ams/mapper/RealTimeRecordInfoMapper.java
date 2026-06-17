package com.chinaunicom.ams.mapper;

import com.chinaunicom.ams.common.page.IPageInfo;
import com.chinaunicom.ams.entity.RealTimeRecordInfo;
import com.chinaunicom.ams.model.AttendanceRecordModel;
import com.chinaunicom.ams.model.RealTimeRecordModel;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;

@Repository
public interface RealTimeRecordInfoMapper extends BaseMapper<RealTimeRecordInfo> {
    /**
     * 考勤班次点位轨迹查询
     */
    List<RealTimeRecordModel> attendanceRealTimeQuery(@Param("attendance") AttendanceRecordModel model);
}