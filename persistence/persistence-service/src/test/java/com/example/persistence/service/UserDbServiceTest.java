package com.example.persistence.service;

import com.example.persistence.model.entity.User;
import com.example.persistence.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

class UserDbServiceTest {

    private final UserRepository repository = Mockito.mock(UserRepository.class);
    private final UserDbService service = new UserDbService(repository);

    @Test
    void testGetUserByName() {
        User validUser = new User();
        validUser.setName("konovaletsj");
        Mockito.when(repository.findByName(validUser.getName())).thenReturn(Optional.of(validUser));

        // Null
        Assertions.assertThrows(EntityNotFoundException.class, () -> service.getUserByName(null));

        // Non existing
        Assertions.assertThrows(EntityNotFoundException.class, () -> service.getUserByName("test"));

        // Existing
        User actual = service.getUserByName(validUser.getName());
        Assertions.assertEquals(validUser, actual);
    }

}