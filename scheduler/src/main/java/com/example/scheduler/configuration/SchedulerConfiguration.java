package com.example.scheduler.configuration;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@Configuration(proxyBeanMethods = false)
@ComponentScan(basePackages = "com.example.persistence.service", lazyInit = true)
class SchedulerConfiguration {
}
