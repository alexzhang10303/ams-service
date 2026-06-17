package com.chinaunicom.ams.common.springconfig;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

/**
 * Spring默认连接池配置信息
 *
 * @author：Caozhitong. Created in 2019/01/18 15:20
 */
@Data
@Component
@PropertySource(value = "classpath:properties/${spring.profiles.active}/thread-pool.properties")
@ConfigurationProperties(prefix = "spring.pool")
public class SpringExecutorPoolConfiguration {

    private Integer corePoolSize;
    private Integer maxPoolSize;
    private Integer queueSize;
    private Integer keepAlive;
    private String threadNamePrefix;

    @Bean(destroyMethod = "destroy")
    protected ThreadPoolTaskExecutor threadPoolTaskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(corePoolSize);
        executor.setMaxPoolSize(maxPoolSize);
        executor.setQueueCapacity(queueSize);
        executor.setKeepAliveSeconds(keepAlive);
        executor.setThreadNamePrefix(threadNamePrefix);
        // 所有任务完成后关闭线程池
        executor.setWaitForTasksToCompleteOnShutdown(true);
        // 等待5秒
        executor.setAwaitTerminationSeconds(5);
        return executor;
    }
}
