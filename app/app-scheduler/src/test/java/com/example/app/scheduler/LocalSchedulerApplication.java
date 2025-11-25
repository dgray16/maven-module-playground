package com.example.app.scheduler;

import com.example.common.app.ApplicationInitializer;
import com.example.common.test.BasePostgresqlContainer;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.containers.PostgreSQLContainer;

class LocalSchedulerApplication {

    static void main() {
        new SpringApplicationBuilder(SchedulerApplication.class)
                .sources(LocalSchedulerApplication.class, Configuration.class, ApplicationInitializer.class)
                .properties("spring.jpa.generate-ddl=true")
                .run();
    }

    static class Configuration {

        @Bean
        @ServiceConnection
        PostgreSQLContainer<?> postgresql() {
            return BasePostgresqlContainer.container();
        }

    }

}
