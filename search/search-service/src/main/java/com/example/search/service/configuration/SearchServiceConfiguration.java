package com.example.search.service.configuration;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@ComponentScan(basePackages = "com.example.search.repository", lazyInit = true)
class SearchServiceConfiguration {
}
