package com.example.persistence.repository;

import com.example.persistence.model.base.AbstractIdentifiable;
import com.example.persistence.model.entity.User;
import com.example.persistence.repository.base.AbstractRepositoryTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class UserRepositoryTest extends AbstractRepositoryTest {

    @Inject
    private UserRepository repository;

    @Test
    void testFindAllByName() {
        User entity = userEntityFactory.create();

        // Null
        Assertions.assertFalse(repository.findByName(null).isPresent());

        // Non existing
        Assertions.assertFalse(repository.findByName("test").isPresent());

        // Existing
        long actual = repository.findByName(entity.getName()).map(AbstractIdentifiable::getId).orElseThrow();
        Assertions.assertEquals(entity.getId(), actual);
    }

}