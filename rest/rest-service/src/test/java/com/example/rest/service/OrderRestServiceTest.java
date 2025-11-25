package com.example.rest.service;

import com.example.persistence.model.entity.Order;
import com.example.persistence.model.entity.User;
import com.example.persistence.service.OrderDbService;
import com.example.persistence.service.UserDbService;
import com.example.rest.converter.v1.OrderToOrderDtoConverter;
import com.example.rest.data.v1.dto.OrderDto;
import com.example.rest.service.base.AbstractRestServiceTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

class OrderRestServiceTest extends AbstractRestServiceTest {

    private final OrderDbService orderDbService = Mockito.mock(OrderDbService.class);
    private final UserDbService userDbService = Mockito.mock(UserDbService.class);

    private final OrderRestService orderRestService = new OrderRestService(orderDbService, userDbService);

    @BeforeEach
    void setupMethod() {
        super.setupMethod(orderRestService, Set.of(new OrderToOrderDtoConverter()));
    }

    @Test
    void testGetOrdersByUser() {
        User user = new User();
        user.setId(0L);

        Order order = new Order();
        order.setId(1L);
        order.setUser(user);

        Mockito.when(userDbService.reference(user.getId())).thenReturn(user);
        Mockito.when(orderDbService.getOrdersByUser(user)).thenReturn(List.of(order));

        // Non existing
        Assertions.assertTrue(orderRestService.getOrdersByUser(-1L).isEmpty());

        // Existing
        Set<Long> actual = orderRestService
                .getOrdersByUser(user.getId())
                .stream()
                .map(OrderDto::id)
                .collect(Collectors.toUnmodifiableSet());
        Assertions.assertEquals(Set.of(order.getId()), actual);

    }
}
