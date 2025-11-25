package com.example.persistence.repository;

import com.example.persistence.model.entity.Order;
import com.example.persistence.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findAllByUser(final User user);

}
