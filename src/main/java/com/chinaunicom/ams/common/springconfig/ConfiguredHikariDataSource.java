package com.chinaunicom.ams.common.springconfig;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.Bindable;
import org.springframework.boot.context.properties.bind.Binder;
import org.springframework.boot.context.properties.source.ConfigurationPropertyName;
import org.springframework.boot.context.properties.source.ConfigurationPropertyNameAliases;
import org.springframework.boot.context.properties.source.ConfigurationPropertySource;
import org.springframework.boot.context.properties.source.MapConfigurationPropertySource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

/**
 * Spring数据库连接池配置信息
 *
 * @author：Caozhitong. Created in 2019/01/18 15:20
 */
@Data
@Component
@PropertySource(value = "classpath:properties/${spring.profiles.active}/datasource-pool.properties")
@ConfigurationProperties(prefix = "app.datasource")
public class ConfiguredHikariDataSource extends HikariConfig {

    /**
     * Jdbc数据源配置
     *
     * @return
     */
    @Bean(destroyMethod = "close")
    public HikariDataSource dataSource() {
        HikariDataSource hikariDataSource = new HikariDataSource(this);
        ConfigurationPropertySource source = new MapConfigurationPropertySource(this.getDataSourceProperties());
        ConfigurationPropertyNameAliases aliases = new ConfigurationPropertyNameAliases();
        aliases.addAliases("url", new String[]{"jdbc-url"});
        aliases.addAliases("username", new String[]{"user"});
        Binder binder = new Binder(new ConfigurationPropertySource[]{source.withAliases(aliases)});
        binder.bind(ConfigurationPropertyName.EMPTY, Bindable.ofInstance(hikariDataSource));
        return hikariDataSource;
    }
}
