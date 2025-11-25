package com.example.search.service;

import com.example.search.model.base.ElasticAbstractIdentifiable;
import com.example.search.model.entity.ElasticsearchUser;
import com.example.search.repository.UserElasticsearchRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

class UserElasticsearchServiceTest {

    private final UserElasticsearchRepository repository = Mockito.mock(UserElasticsearchRepository.class);
    private final UserElasticsearchService service = new UserElasticsearchService(repository);

    @Test
    void testFindUsersByName() {
        ElasticsearchUser entity = new ElasticsearchUser();
        entity.setId(1L);
        entity.setName("sahajdachnyj");

        Mockito.when(repository.findAllByName(entity.getName())).thenReturn(List.of(entity));

        // Null
        Assertions.assertTrue(service.findUsersByName(null).isEmpty());

        // Non existing
        Assertions.assertTrue(service.findUsersByName("test").isEmpty());

        // Existing
        Set<Long> actual = service
                .findUsersByName(entity.getName())
                .stream()
                .map(ElasticAbstractIdentifiable::getId)
                .collect(Collectors.toUnmodifiableSet());
        Assertions.assertEquals(Set.of(entity.getId()), actual);
    }

}