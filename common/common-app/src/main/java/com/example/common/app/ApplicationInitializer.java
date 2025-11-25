package com.example.common.app;

import com.example.persistence.model.entity.Order;
import com.example.persistence.model.entity.User;
import com.example.persistence.repository.OrderRepository;
import com.example.persistence.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.transaction.annotation.Transactional;

public class ApplicationInitializer implements ApplicationListener<ApplicationReadyEvent> {

    private static final Logger LOG = LoggerFactory.getLogger(ApplicationInitializer.class);

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    private User user1;

    public ApplicationInitializer(final UserRepository userRepository, final OrderRepository orderRepository) {
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    @Transactional
    public void onApplicationEvent(final ApplicationReadyEvent event) {
        LOG.info("About to initialize database");

        createUsers();
        createOrders();

        LOG.info("Database initialization finished");
    }

    private void createOrders() {
        createOrder1();
    }

    private void createOrder1() {
        Order entity = new Order();
        entity.setUser(user1);
        orderRepository.save(entity);
    }

    private void createUsers() {
        user1 = createUser1();
    }

    private User createUser1() {
        User entity = new User();
        entity.setName("volodymyr");
        return userRepository.save(entity);
    }
}
