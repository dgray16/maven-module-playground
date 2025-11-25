package com.example.rest.converter.v1;

import com.example.persistence.model.entity.Order;
import com.example.persistence.model.entity.User;
import com.example.rest.data.v1.dto.OrderDto;
import com.example.rest.data.v1.dto.UserDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.stream.Collectors;

@Component
public class OrderToOrderDtoConverter implements Converter<Order, OrderDto> {

    private static final Logger LOG = LoggerFactory.getLogger(OrderToOrderDtoConverter.class);

    @Override
    @Transactional(readOnly = true, propagation = Propagation.MANDATORY)
    public OrderDto convert(final Order entity) {
        LOG.debug("About to run convert for {} id={}", entity.getClass().getSimpleName(), entity.getId());
        return new OrderDto(entity.getId(), entity.getPartNumber(), entity.getUser().getId());
    }
}
