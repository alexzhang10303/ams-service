package com.chinaunicom.ams.scheduler;

import com.chinaunicom.ams.mapper.AttendanceRecordInfoMapper;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * @description: 通用定时任务
 * @date: 2021-06-28 11:00
 * @author: Caozhitong
 * @copyright: 2021, All Rights Reserved.
 */
@Component
@Slf4j
public class CommonScheduled {
    @Autowired
    private AttendanceRecordInfoMapper attendanceRecordInfoMapper;

    /**
     * 持有锁的最短时间：5分钟
     */
    private static final String lockAtLeast = "PT5M";

    /**
     * 持有锁的最长时间：120分钟
     */
    private static final String lockAtMost = "PT120M";

    @Scheduled(cron = "0 0 0/1 * * ? ")
    @SchedulerLock(name = "commonSched", lockAtLeastFor = lockAtLeast, lockAtMostFor = lockAtMost)
    public void commonSched() {

        //更新考勤状态
        if (attendanceRecordInfoMapper.selectCountByUnUpdateStatus() != 0){
            if (attendanceRecordInfoMapper.updateAttendanceStatus() <= 0){
                log.error("考勤状态更新异常！");
            }
        }
    }
}
