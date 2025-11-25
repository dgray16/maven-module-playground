package com.example.mail;

import com.example.common.mail.EmailType;
import com.example.common.mail.SendEmailCommand;
import com.example.common.test.BaseMailhogContainer;
import com.example.mail.base.MailTestConfiguration;
import jakarta.inject.Inject;
import org.awaitility.Awaitility;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;
import org.testcontainers.containers.GenericContainer;

import java.util.Map;

@SpringBootTest(classes = MailTestConfiguration.class)
class MailListenerTest {

    private static final GenericContainer<?> CONTAINER = BaseMailhogContainer.container();

    static {
        CONTAINER.start();
    }

    @DynamicPropertySource
    static void properties(DynamicPropertyRegistry registry) {
        registry.add("spring.mail.host", CONTAINER::getHost);
        registry.add("spring.mail.port", () -> CONTAINER.getMappedPort(1025));
    }

    private final RestClient restClient = RestClient.builder()
            .baseUrl("http://%s:%d/api/v2".formatted(CONTAINER.getHost(), CONTAINER.getMappedPort(8025)))
            .build();

    @Inject
    private ApplicationEventPublisher publisher;

    @ParameterizedTest
    @EnumSource(value = EmailType.class)
    void testSendEmail(final EmailType emailType) {
        String recipient = emailType + "@test.com";

        publisher.publishEvent(new SendEmailCommand(this, recipient, emailType));

        String uri = UriComponentsBuilder
                .fromPath("/search")
                .queryParam("query", recipient)
                .queryParam("kind", "to")
                .toUriString();

        Awaitility
                .await()
                .until(
                        () -> restClient.get().uri(uri).retrieve().body(Map.class),
                        m -> (int) m.getOrDefault("total", 0) == 1
                );
    }

}