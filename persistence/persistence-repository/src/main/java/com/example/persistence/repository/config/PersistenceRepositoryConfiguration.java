package com.example.persistence.repository.config;

import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.repository.config.BootstrapMode;

@EnableAutoConfiguration
@Configuration(proxyBeanMethods = false)
@EntityScan("com.example.persistence.model.entity")
@EnableJpaRepositories(basePackages = "com.example.persistence.repository", bootstrapMode = BootstrapMode.DEFERRED)
class PersistenceRepositoryConfiguration {
}
