package com.example.persistence.repository.factory;

import com.example.persistence.model.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserEntityFactory extends EntityFactory<User> {

    @Override
    protected User entity() {
        User entity = new User();

        entity.setName("petliura");

        return entity;
    }

}
