package com.example.rest.converter.v1;

import com.example.persistence.model.entity.Order;
import com.example.persistence.model.entity.User;
import com.example.rest.data.v1.dto.OrderDto;
import com.example.rest.data.v1.dto.UserDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.lang.invoke.MethodHandles;
import java.util.Set;

class OrderToOrderDtoConverterTest {

    private final OrderToOrderDtoConverter converter = new OrderToOrderDtoConverter();

    @Test
    void testConvert() {
        User user = new User();
        user.setId(0L);

        Order order = new Order();
        order.setId(1L);
        order.setUser(user);

        OrderDto actual = converter.convert(order);

        OrderDto expected = new OrderDto(order.getId(), order.getPartNumber(), order.getUser().getId());
        Assertions.assertEquals(expected, actual);
    }

}