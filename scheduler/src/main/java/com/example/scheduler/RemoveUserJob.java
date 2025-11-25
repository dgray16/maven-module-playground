package com.example.scheduler;

import com.example.persistence.model.base.AbstractIdentifiable;
import com.example.persistence.service.UserDbService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Component
class RemoveUserJob {

    private static final Logger LOG = LoggerFactory.getLogger(RemoveUserJob.class);

    private final UserDbService userDbService;

    RemoveUserJob(final UserDbService userDbService) {
        this.userDbService = userDbService;
    }

    @Transactional
    @Scheduled(fixedRate = 12L, timeUnit = TimeUnit.HOURS)
    void removeUsers() {
        LOG.debug("About to start {}", getClass().getSimpleName());

        final Set<Long> ids = userDbService.getInactive().map(AbstractIdentifiable::getId).collect(Collectors.toUnmodifiableSet());
        LOG.debug("Found {} users for removal", ids.size());

        ids.forEach(userDbService::remove);
    }

}
