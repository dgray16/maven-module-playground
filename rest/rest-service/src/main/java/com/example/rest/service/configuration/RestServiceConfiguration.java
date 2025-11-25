package com.example.rest.service.configuration;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@ComponentScan(
        basePackages = {
                "com.example.persistence.service", "com.example.search.service", "com.example.rest.converter", "com.example.mail"
        },
        lazyInit = true
)
class RestServiceConfiguration {
}
