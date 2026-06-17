package com.chinaunicom.ams.service;

import com.chinaunicom.ams.AmsApplication;
import com.chinaunicom.ams.common.constant.Constants;
import com.chinaunicom.ams.common.util.JwtTokenUtil;
import com.chinaunicom.ams.dto.AttendanceRecordInfoDto;
import junit.framework.TestCase;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

/**
 * @description:
 * @date: 2021-04-02 14:00
 * @author: Caozhitong
 * @copyright: 2021, All Rights Reserved.
 */
@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ContextConfiguration(classes = {AmsApplication.class})
public class AppServiceTest {

    @Resource
    private AppService appService;

    @Test
    public void testQueryAttendanceInfo() {
        AttendanceRecordInfoDto attendanceRecordInfoDto = new AttendanceRecordInfoDto();
        attendanceRecordInfoDto.setStartDate("2021-04-01");
        attendanceRecordInfoDto.setEndDate("2021-04-01");
        attendanceRecordInfoDto.setUserId(1L);
        JwtTokenUtil.set(Constants.GLOBAL_USER_ID, 1L);
        appService.queryAttendanceInfo(attendanceRecordInfoDto);
    }
}