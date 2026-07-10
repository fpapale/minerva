package com.olidata.minerva.tenant.config;

import com.olidata.minerva.tenant.routing.MultiTenantDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@Configuration
public class TenantConfig {

    @Bean
    @Primary
    public DataSource dataSource() {
        MultiTenantDataSource routingDataSource = new MultiTenantDataSource();

        Map<Object, Object> targetDataSources = new HashMap<>();

        // Tenant 1 Database (In-Memory H2 per test)
        DataSource tenant1DataSource = createDataSource("jdbc:h2:mem:minerva_tenant1;DB_CLOSE_DELAY=-1", "sa", "");
        targetDataSources.put("tenant1", tenant1DataSource);

        // Tenant 2 Database (In-Memory H2 per test)
        DataSource tenant2DataSource = createDataSource("jdbc:h2:mem:minerva_tenant2;DB_CLOSE_DELAY=-1", "sa", "");
        targetDataSources.put("tenant2", tenant2DataSource);

        // Fallback Default Database
        DataSource defaultDataSource = createDataSource("jdbc:h2:mem:minerva_default;DB_CLOSE_DELAY=-1", "sa", "");
        targetDataSources.put("default", defaultDataSource);

        routingDataSource.setTargetDataSources(targetDataSources);
        routingDataSource.setDefaultTargetDataSource(defaultDataSource);
        routingDataSource.afterPropertiesSet();

        return routingDataSource;
    }

    private DataSource createDataSource(String url, String username, String password) {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("org.h2.Driver");
        dataSource.setUrl(url);
        dataSource.setUsername(username);
        dataSource.setPassword(password);
        return dataSource;
    }
}
