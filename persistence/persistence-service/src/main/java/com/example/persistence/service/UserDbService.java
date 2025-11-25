package com.example.persistence.service;

import com.example.persistence.model.entity.User;
import com.example.persistence.repository.UserRepository;
import com.example.persistence.service.base.AbstractDbService;
import jakarta.annotation.Nonnull;
import jakarta.persistence.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Stream;

@Service
public class UserDbService extends AbstractDbService<User> {

    private static final Logger LOG = LoggerFactory.getLogger(UserDbService.class);

    private final UserRepository repository;

    public UserDbService(final UserRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public User getUserByName(@Nonnull final String name) {
        LOG.debug("About to get user by name={}", name);
        return repository.findByName(name).orElseThrow(EntityNotFoundException::new);
    }

    @Transactional(readOnly = true)
    public Stream<User> getInactive() {
        LOG.debug("About to get inactive users");
        return repository.findAllByActiveIsFalse();
    }
}
