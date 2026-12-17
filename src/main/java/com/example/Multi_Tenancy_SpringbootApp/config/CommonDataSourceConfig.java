package com.example.Multi_Tenancy_SpringbootApp.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@Configuration
public class CommonDataSourceConfig {

    @Bean("commonDataSource")
    public DataSource commonDataSource(
            @Value("${spring.datasource.common.jdbc-url}")
            String url,
            @Value("${spring.datasource.common.username}")
            String username,
            @Value("${spring.datasource.common.password}")
            String password
    ){

        HikariConfig hikariConfig = new HikariConfig();
        hikariConfig.setJdbcUrl(url);
        hikariConfig.setUsername(username);
        hikariConfig.setPassword(password);
        hikariConfig.setDriverClassName("org.postgresql.Driver");
        hikariConfig.setPoolName("common-pool");
        hikariConfig.setMaximumPoolSize(5);
        return  new HikariDataSource(hikariConfig);
    }

    @Bean("commonJdbcTemplate")
    public JdbcTemplate commonJdbcTemplate(
            @Qualifier("commonDataSource")
            DataSource dataSource) {

        return new JdbcTemplate(dataSource);
    }


}
