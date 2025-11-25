package com.example.persistence.model;

import com.example.persistence.model.entity.Order;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class OrderTest {

    @Test
    void testToString() {
        Order entity = new Order();

        // Null
        Assertions.assertEquals("Order{id=null}", entity.toString());

        // Not null
        entity.setId(0L);
        Assertions.assertEquals("Order{id=0}", entity.toString());
    }

}