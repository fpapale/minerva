package com.olidata.minerva;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

// Escludiamo DataSourceAutoConfiguration per configurare manualmente il routing dei database multitenant in TenantConfig
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class MinervaApplication {

    public static void main(String[] args) {
        SpringApplication.run(MinervaApplication.class, args);
    }
}
