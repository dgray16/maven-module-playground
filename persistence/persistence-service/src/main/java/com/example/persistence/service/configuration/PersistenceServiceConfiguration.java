package com.example.persistence.service.configuration;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@ComponentScan(basePackages = "com.example.persistence.repository", lazyInit = true)
class PersistenceServiceConfiguration {
}
