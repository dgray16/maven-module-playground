package com.example.persistence.model;

import com.example.persistence.model.entity.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class UserTest {

    @Test
    void testToString() {
        User entity = new User();

        // Null
        Assertions.assertEquals("User{id=null}", entity.toString());

        // Not null
        entity.setId(0L);
        Assertions.assertEquals("User{id=0}", entity.toString());
    }

}