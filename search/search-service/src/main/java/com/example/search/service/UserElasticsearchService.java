package com.example.search.service;

import com.example.search.model.entity.ElasticsearchUser;
import com.example.search.repository.UserElasticsearchRepository;
import jakarta.annotation.Nonnull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserElasticsearchService {

    private static final Logger LOG = LoggerFactory.getLogger(UserElasticsearchService.class);

    private final UserElasticsearchRepository repository;

    public UserElasticsearchService(final UserElasticsearchRepository repository) {
        this.repository = repository;
    }

    public List<ElasticsearchUser> findUsersByName(@Nonnull final String name) {
        LOG.debug("About to find users by name={}", name);
        return repository.findAllByName(name);
    }

}
