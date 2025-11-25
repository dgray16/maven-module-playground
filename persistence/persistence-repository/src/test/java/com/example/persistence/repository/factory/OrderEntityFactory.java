package com.example.persistence.repository.factory;

import com.example.persistence.model.entity.Order;
import com.example.persistence.model.entity.User;
import jakarta.inject.Inject;
import org.springframework.stereotype.Component;

@Component
public class OrderEntityFactory extends EntityFactory<Order> {

    @Inject
    private UserEntityFactory userEntityFactory;

    @Override
    protected Order entity() {
        Order entity = new Order();

        entity.setUser(userEntityFactory.create());

        return entity;
    }

}
