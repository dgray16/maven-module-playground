package com.example.app.scheduler;

import org.springframework.boot.SpringApplication;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan(basePackages = "com.example.scheduler")
class SchedulerApplication {

    private SchedulerApplication() {}

    static void main() {
        SpringApplication.run(SchedulerApplication.class);
    }
}
