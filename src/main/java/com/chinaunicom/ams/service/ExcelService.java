package com.chinaunicom.ams.service;

import com.chinaunicom.ams.dto.UserDto;
import org.apache.catalina.User;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public interface ExcelService {
    /**
     * 导出随机报表
     *
     * @param
     * @return
     */
    void exportRandom(UserDto userDto,HttpServletResponse response) throws IOException;
    /**
     * 导出驻点报表
     *
     * @param
     * @return
     */
    void exportStation(UserDto userDto,HttpServletResponse response) throws IOException;
    /**
     * 导出月度考勤报表
     *
     * @param
     * @return
     */
    void exportAttendanceOfMonth(UserDto userDto,HttpServletResponse response) throws IOException;
    /**
     * 导出月度请假报表
     *
     * @param
     * @return
     */
    void exportLeaveMonth(UserDto userDto,HttpServletResponse response) throws IOException;


    void exportTeamReport(UserDto userDto, HttpServletResponse response)throws IOException;

    void exportAttendanceReport(UserDto userDto,HttpServletResponse response)throws IOException;
}
