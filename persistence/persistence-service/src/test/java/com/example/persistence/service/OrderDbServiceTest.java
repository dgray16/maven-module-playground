package com.example.persistence.service;

import com.example.persistence.model.base.AbstractIdentifiable;
import com.example.persistence.model.entity.Order;
import com.example.persistence.model.entity.User;
import com.example.persistence.repository.OrderRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

class OrderDbServiceTest {

    private final OrderRepository repository = Mockito.mock(OrderRepository.class);
    private final OrderDbService service = new OrderDbService(repository);

    @Test
    void testGetUserByName() {
        User user = new User();
        user.setName("konovaletsj");
        user.setId(0L);

        Order order = new Order();
        order.setId(1L);

        Mockito.when(repository.findAllByUser(user)).thenReturn(List.of(order));

        // Non existing
        Assertions.assertTrue(service.getOrdersByUser(new User()).isEmpty());

        // Existing
        Set<Long> actual = service
                .getOrdersByUser(user)
                .stream()
                .map(AbstractIdentifiable::getId)
                .collect(Collectors.toUnmodifiableSet());
        Assertions.assertEquals(Set.of(order.getId()), actual);
    }

}