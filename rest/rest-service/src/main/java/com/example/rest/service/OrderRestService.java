package com.example.rest.service;

import com.example.persistence.service.OrderDbService;
import com.example.persistence.service.UserDbService;
import com.example.rest.data.v1.dto.OrderDto;
import com.example.rest.service.base.AbstractRestService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class OrderRestService extends AbstractRestService {

    private static final Logger LOG = LoggerFactory.getLogger(OrderRestService.class);

    private final OrderDbService orderDbService;
    private final UserDbService userDbService;

    public OrderRestService(final OrderDbService orderDbService, final UserDbService userDbService) {
        this.orderDbService = orderDbService;
        this.userDbService = userDbService;
    }

    @Transactional(readOnly = true)
    public Set<OrderDto> getOrdersByUser(long userId) {
        LOG.debug("About to get orders by user id={}", userId);
        return orderDbService
                .getOrdersByUser(userDbService.reference(userId))
                .stream()
                .map(o -> conversionService.convert(o, OrderDto.class))
                .collect(Collectors.toUnmodifiableSet());
    }

}
