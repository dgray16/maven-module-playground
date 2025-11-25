package com.example.rest.data.v1.dto;

import java.util.UUID;

public record OrderDto(long id, UUID partNumber, long userId) {
}
