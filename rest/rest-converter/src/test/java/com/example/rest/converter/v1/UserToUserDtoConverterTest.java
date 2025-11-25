package com.example.rest.converter.v1;

import com.example.persistence.model.entity.Order;
import com.example.persistence.model.entity.User;
import com.example.rest.data.v1.dto.OrderDto;
import com.example.rest.data.v1.dto.UserDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.lang.invoke.MethodHandles;
import java.util.Set;

class UserToUserDtoConverterTest {

    private final UserToUserDtoConverter converter = new UserToUserDtoConverter();

    @Test
    void testConvert() throws IllegalAccessException, NoSuchFieldException {
        User entity = new User();
        entity.setId(1L);
        entity.setName("zaluzshnyj");

        Order order = new Order();

        MethodHandles
                .privateLookupIn(User.class, MethodHandles.lookup())
                .findVarHandle(User.class, "orders", Set.class)
                .set(entity, Set.of(order));

        UserDto actual = converter.convert(entity);

        UserDto expected = new UserDto(entity.getId(), entity.getName(), Set.of(new UserDto.OrderDto(order.getPartNumber())));
        Assertions.assertEquals(expected, actual);
    }

}