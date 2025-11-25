package com.example.persistence.service;

import com.example.persistence.model.entity.Order;
import com.example.persistence.model.entity.User;
import com.example.persistence.repository.OrderRepository;
import jakarta.annotation.Nonnull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderDbService {

    private static final Logger LOG = LoggerFactory.getLogger(OrderDbService.class);

    private final OrderRepository repository;

    public OrderDbService(final OrderRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true, propagation = Propagation.MANDATORY)
    public List<Order> getOrdersByUser(@Nonnull final User user) {
        LOG.debug("About to get orders by user id={}", user.getId());
        return repository.findAllByUser(user);
    }
}
