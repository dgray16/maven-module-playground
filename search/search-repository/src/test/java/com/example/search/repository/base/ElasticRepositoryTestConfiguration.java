package com.example.search.repository.base;

import org.springframework.context.annotation.ComponentScan;

@ComponentScan(basePackages = "com.example.search.repository", lazyInit = true)
class ElasticRepositoryTestConfiguration {
}
