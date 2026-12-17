package com.example.Multi_Tenancy_SpringbootApp.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import org.flywaydb.core.Flyway;

@Configuration
public class RoutingConfig {

    @Primary
    @Bean(name = "tenantDataSource")
    public DataSource tenantDataSource(
            @Qualifier("commonJdbcTemplate") JdbcTemplate  jdbcTemplate
            ) {

        Map<Object, Object> tergetDataSources = new HashMap<>();

        String sql = """
                SELECT  tenant_id, db_url, db_username, db_password FROM tenant_config WHERE active=true
                """;
        jdbcTemplate.query(sql, rs-> {

            String tenantId = rs.getString("tenant_id");


            HikariConfig hikariConfig = new HikariConfig();
            hikariConfig.setJdbcUrl( rs.getString("db_url"));
            hikariConfig.setUsername(rs.getString("db_username"));
            hikariConfig.setPassword(rs.getString("db_password"));
            hikariConfig.setDriverClassName("org.postgresql.Driver");
            hikariConfig.setPoolName(tenantId+"-pool");
            hikariConfig.setMaximumPoolSize(10);
            hikariConfig.setMinimumIdle(1);

            HikariDataSource dataSource = new HikariDataSource(hikariConfig);
            tergetDataSources.put(tenantId.toUpperCase(Locale.ROOT), dataSource);
        });


       if(tergetDataSources.isEmpty()){
           try {
               throw new IllegalAccessException("no tenant configuration found");
           } catch (IllegalAccessException e) {
               throw new RuntimeException(e);
           }
       }

        migrateTenantDatabases(tergetDataSources);

        TenantRoutingDataSource routingDataSource = new TenantRoutingDataSource();
        routingDataSource.setTargetDataSources(tergetDataSources);
        routingDataSource.setLenientFallback(false);
        routingDataSource.setDefaultTargetDataSource(tergetDataSources.get("TEST"));
        routingDataSource.afterPropertiesSet();

        return routingDataSource;

    }

    @Bean(name = "tenantJdbcTemplate")
    public JdbcTemplate tenantJdbcTemplate(
            @Qualifier("tenantDataSource")
            DataSource dataSource) {

        return new JdbcTemplate(dataSource);
    }

    @Bean(name = {"tenantTransactionManager", "transactionManager"})
    @Primary
    public PlatformTransactionManager tenantTransactionManager(
            @Qualifier("entityManagerFactory")
            EntityManagerFactory entityManagerFactory) {

        return new JpaTransactionManager(entityManagerFactory);
    }



    private void migrateTenantDatabases(
            Map<Object, Object> targetDataSources) {

        for (Object value : targetDataSources.values()) {

            DataSource dataSource = (DataSource) value;

            Flyway.configure()
                    .dataSource(dataSource)
                    .locations("classpath:db/migration")
                    .baselineVersion("1")
                    .baselineOnMigrate(true)
                    .load()
                    .migrate();
        }
    }
}
