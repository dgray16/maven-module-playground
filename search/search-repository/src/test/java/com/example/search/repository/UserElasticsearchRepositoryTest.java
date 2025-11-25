package com.example.search.repository;

import com.example.search.model.base.ElasticAbstractIdentifiable;
import com.example.search.model.entity.ElasticsearchUser;
import com.example.search.repository.base.AbstractElasticRepositoryTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Set;
import java.util.stream.Collectors;

class UserElasticsearchRepositoryTest extends AbstractElasticRepositoryTest<ElasticsearchUser> {

    @Autowired
    private UserElasticsearchRepository repository;

    @Test
    void testFindAllByName() {
        ElasticsearchUser entity = userEntityFactory.create(eu -> eu.setId(1L));
        refresh();

        // Null
        Assertions.assertTrue(repository.findAllByName(null).isEmpty());

        // Non existing
        Assertions.assertTrue(repository.findAllByName("test").isEmpty());

        // Existing
        Set<Long> actual = repository
                .findAllByName(entity.getName())
                .stream()
                .map(ElasticAbstractIdentifiable::getId)
                .collect(Collectors.toUnmodifiableSet());
        Assertions.assertEquals(Set.of(entity.getId()), actual);
    }
}