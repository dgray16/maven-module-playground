package com.example.rest.controller.v1;

import com.example.rest.controller.ControllerConstants;
import com.example.rest.data.v1.dto.OrderDto;
import com.example.rest.service.OrderRestService;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import java.util.Set;
import java.util.UUID;

class OrderControllerTest {

    private final OrderRestService orderRestService = Mockito.mock(OrderRestService.class);
    private final MockMvcTester mockMvc = MockMvcTester.of(new OrderController(orderRestService));

    @Test
    void testGetOrdersByUser() {
        long orderId = 0L;
        long userId = 1L;
        Mockito.when(orderRestService.getOrdersByUser(orderId)).thenReturn(Set.of(new OrderDto(orderId, UUID.randomUUID(), userId)));

        MockMvcTester.MockMvcRequestBuilder mvcRequest = mockMvc
                .get()
                .uri(ControllerConstants.API_V1 + "/orders-by-user")
                .param("userId", String.valueOf(userId));

        Assertions
                .assertThat(mvcRequest)
                .hasStatusOk()
                .hasContentType(MediaType.APPLICATION_JSON);
    }

}