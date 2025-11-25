package com.example.search.repository.configuration;

import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.elasticsearch.repository.config.EnableElasticsearchRepositories;

@EnableAutoConfiguration
@Configuration(proxyBeanMethods = false)
@EnableElasticsearchRepositories(basePackages = "com.example.search.repository")
class SearchRepositoryConfiguration {
}
