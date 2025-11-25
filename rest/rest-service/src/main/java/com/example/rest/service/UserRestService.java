package com.example.rest.service;

import com.example.common.mail.EmailType;
import com.example.common.mail.SendEmailCommand;
import com.example.persistence.service.UserDbService;
import com.example.rest.data.v1.dto.UserDto;
import com.example.rest.data.v1.dto.UserSearchDto;
import com.example.rest.service.base.AbstractRestService;
import com.example.search.service.UserElasticsearchService;
import jakarta.annotation.Nonnull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserRestService extends AbstractRestService {

    private static final Logger LOG = LoggerFactory.getLogger(UserRestService.class);

    private final UserDbService userDbService;
    private final UserElasticsearchService userElasticsearchService;
    private final ApplicationEventPublisher applicationEventPublisher;

    public UserRestService(final UserDbService userDbService,
                           final UserElasticsearchService userElasticsearchService,
                           final ApplicationEventPublisher applicationEventPublisher) {
        this.userDbService = userDbService;
        this.userElasticsearchService = userElasticsearchService;
        this.applicationEventPublisher = applicationEventPublisher;
    }

    @Transactional(readOnly = true)
    public UserDto getUserByName(@Nonnull String name) {
        LOG.debug("About to get user by name={}", name);
        return conversionService.convert(userDbService.getUserByName(name), UserDto.class);
    }

    public Set<UserSearchDto> searchUsersByName(@Nonnull final String name) {
        LOG.debug("About to search users by name={} ", name);
        return userElasticsearchService
                .findUsersByName(name)
                .stream()
                .map(eu -> conversionService.convert(eu, UserSearchDto.class))
                .collect(Collectors.toUnmodifiableSet());
    }

    @Transactional(readOnly = true)
    public void sendWelcomeEmail(long userId) {
        LOG.debug("About to send welcome email for user id={}", userId);
        String recipient = userDbService.reference(userId).getName();
        applicationEventPublisher.publishEvent(new SendEmailCommand(this, recipient + "test.com", EmailType.WELCOME));
    }
}
