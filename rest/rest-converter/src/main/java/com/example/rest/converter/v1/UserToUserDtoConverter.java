package com.example.rest.converter.v1;

import com.example.persistence.model.entity.Order;
import com.example.persistence.model.entity.User;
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
public class UserToUserDtoConverter implements Converter<User, UserDto> {

    private static final Logger LOG = LoggerFactory.getLogger(UserToUserDtoConverter.class);

    @Override
    @Transactional(readOnly = true, propagation = Propagation.MANDATORY)
    public UserDto convert(final User entity) {
        LOG.debug("About to run convert for {} id={}", entity.getClass().getSimpleName(), entity.getId());
        Set<UserDto.OrderDto> orders = entity
                .getOrders()
                .stream()
                .map(Order::getPartNumber)
                .map(UserDto.OrderDto::new)
                .collect(Collectors.toUnmodifiableSet());
        return new UserDto(entity.getId(), entity.getName(), orders);
    }
}
