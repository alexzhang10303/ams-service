package com.chinaunicom.ams.common.springconfig;

/**
 * @description: ShecdLock配置
 * @date: 2021-01-13 21:36
 * @copyright: Caozhitong 2021, All Rights Reserved.
 */

import com.zaxxer.hikari.HikariDataSource;
import net.javacrumbs.shedlock.core.LockProvider;
import net.javacrumbs.shedlock.provider.jdbctemplate.JdbcTemplateLockProvider;
import net.javacrumbs.shedlock.spring.annotation.EnableSchedulerLock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AdviceMode;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.TimeZone;

/**
 * ShedLock配置文件
 */
@Configuration
// 每个锁默认持有的时间的30s
// 使用@SchedulerLock加锁，不仅仅是定时任务
@EnableSchedulerLock(mode = AdviceMode.PROXY, defaultLockAtMostFor = "PT30S")
public class ShedLockConfiguration {

    @Autowired
    private HikariDataSource dataSource;

    /**
     * 配置锁实现的方式：此处使用jdbc方式
     *
     * @return
     */
    @Bean
    public LockProvider lockProvider() {
        return new JdbcTemplateLockProvider(
                JdbcTemplateLockProvider.Configuration.builder()
                        .withTableName("TB_SHEDLOCK")
                        .withColumnNames(new JdbcTemplateLockProvider.ColumnNames("NAME",
                                "LOCK_UNTIL", "LOCKED_AT", "LOCKED_BY"))
                        .withJdbcTemplate(new JdbcTemplate(dataSource))
                        .withTimeZone(TimeZone.getTimeZone("Asia/Shanghai"))
                        .build()
        );
    }
}
