package com.example.rest.data.v1.dto;

import java.util.Set;
import java.util.UUID;

public record UserDto(long id, String name, Set<OrderDto> orders) {

    public record OrderDto(UUID partNumber) {}

}
