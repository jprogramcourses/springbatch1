package com.juan.spring.batch.springbatch1;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableJpaRepositories(basePackages = "xx.xxxx.xxxx.repository", entityManagerFactoryRef = "entityManagerFactory", transactionManagerRef = "transactionManager")
@EntityScan(basePackages = "xxx.xxxxx.xxxx.model")
@ActiveProfiles("it")
@EnableTransactionManagement
public class TestProfileJPAConfig {

    @Value("${spring.jpa.packages}")
    private String packages;

    private String driverClassName;

    private String url;

    private String username;

    private String password;

}
