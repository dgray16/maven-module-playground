package com.example.app.rest;

import com.example.common.app.ApplicationInitializer;
import com.example.common.test.BaseElasticsearchContainer;
import com.example.common.test.BaseMailhogContainer;
import com.example.common.test.BasePostgresqlContainer;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.test.util.TestPropertyValues;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.elasticsearch.ElasticsearchContainer;

class LocalRestApplication {

    static void main() {
        new SpringApplicationBuilder(RestApplication.class)
                .initializers(new MailhogInitializer())
                .sources(LocalRestApplication.class, Configuration.class, ApplicationInitializer.class)
                .properties("spring.jpa.generate-ddl=true")
                .run();
    }

    static class Configuration {

        @Bean
        @ServiceConnection
        PostgreSQLContainer<?> postgresql() {
            return BasePostgresqlContainer.container();
        }

        @Bean
        @ServiceConnection
        ElasticsearchContainer elasticsearch() {
            return BaseElasticsearchContainer.container();
        }
    }

    static class MailhogInitializer implements ApplicationContextInitializer<ConfigurableApplicationContext> {

        @Override
        public void initialize(ConfigurableApplicationContext applicationContext) {
            GenericContainer<?> container = BaseMailhogContainer.container();
            container.start();

            TestPropertyValues
                    .of(
                            "spring.mail.host=" + container.getHost(),
                            "spring.mail.port=" + container.getMappedPort(1025)
                    )
                    .applyTo(applicationContext);

            applicationContext.getBeanFactory().registerSingleton("mailHog", container);
        }
    }
}
