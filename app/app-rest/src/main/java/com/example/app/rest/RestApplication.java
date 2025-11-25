package com.example.app.rest;

import org.springframework.boot.SpringApplication;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan(basePackages = "com.example.rest.controller", lazyInit = true)
class RestApplication {

    private RestApplication(){}

    static void main(final String[] args) {
        SpringApplication.run(RestApplication.class);
    }
}
