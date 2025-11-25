package com.example.persistence.repository;

import com.example.persistence.model.base.AbstractIdentifiable;
import com.example.persistence.model.entity.Order;
import com.example.persistence.model.entity.User;
import com.example.persistence.repository.base.AbstractRepositoryTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Set;
import java.util.stream.Collectors;

class OrderRepositoryTest extends AbstractRepositoryTest {

    @Inject
    private OrderRepository repository;

    @Test
    void testFindAllByUser() {
        Order order1 = orderEntityFactory.create();
        User user2 = userEntityFactory.create();

        // Null
        Assertions.assertTrue(repository.findAllByUser(null).isEmpty());

        // Non existing
        Assertions.assertTrue(repository.findAllByUser(user2).isEmpty());

        // Existing
        Set<Long> actual = repository.findAllByUser(order1.getUser())
                .stream()
                .map(AbstractIdentifiable::getId)
                .collect(Collectors.toUnmodifiableSet());
        Assertions.assertEquals(Set.of(order1.getId()), actual);
    }

}