package com.example.rest.controller.v1;

import com.example.rest.controller.ControllerConstants;
import com.example.rest.data.v1.dto.OrderDto;
import com.example.rest.service.OrderRestService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping(value = ControllerConstants.API_V1)
class OrderController {

    private static final Logger LOG = LoggerFactory.getLogger(OrderController.class);

    private final OrderRestService orderRestService;

    OrderController(final OrderRestService orderRestService) {
        this.orderRestService = orderRestService;
    }

    @GetMapping(value = "orders-by-user", produces = MediaType.APPLICATION_JSON_VALUE)
    Set<OrderDto> getUserByName(@Valid @RequestParam(name = "userId") final @Positive long userId) {
        LOG.trace("About to get orders by user id={}", userId);
        return orderRestService.getOrdersByUser(userId);
    }

}
