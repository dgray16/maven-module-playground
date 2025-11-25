package com.example.rest.controller.configuration;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@ComponentScan(basePackages = "com.example.rest.service", lazyInit = true)
class RestControllerConfiguration {
}
