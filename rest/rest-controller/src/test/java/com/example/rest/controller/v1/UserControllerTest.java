package com.example.rest.controller.v1;

import com.example.rest.controller.ControllerConstants;
import com.example.rest.data.v1.dto.UserDto;
import com.example.rest.data.v1.dto.UserSearchDto;
import com.example.rest.service.UserRestService;
import org.assertj.core.api.Assertions;
import org.assertj.core.api.InstanceOfAssertFactories;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.http.converter.json.JacksonJsonHttpMessageConverter;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import java.util.Set;

class UserControllerTest {

    private final UserRestService userRestService = Mockito.mock(UserRestService.class);

    private final MockMvcTester mockMvc = MockMvcTester
            .of(new UserController(userRestService))
            .withHttpMessageConverters(Set.of(new JacksonJsonHttpMessageConverter()));

    @Test
    void testGetUserByName() {
        UserDto dto = new UserDto(0L, "biletskyi", Set.of());
        Mockito.when(userRestService.getUserByName(dto.name())).thenReturn(dto);

        MockMvcTester.MockMvcRequestBuilder mvcRequest = mockMvc
                .get()
                .uri(ControllerConstants.API_V1 + "/users/one-by-name")
                .param("name", dto.name());

        Assertions
                .assertThat(mvcRequest)
                    .hasStatusOk()
                    .hasContentType(MediaType.APPLICATION_JSON)
                .bodyJson()
                .convertTo(UserDto.class)
                    .isEqualTo(dto);
    }

    @Test
    void testSearchUsersByName() {
        UserSearchDto dto = new UserSearchDto(1L, "khmelnytskyi");
        Mockito.when(userRestService.searchUsersByName(dto.name())).thenReturn(Set.of(dto));

        MockMvcTester.MockMvcRequestBuilder mvcRequest = mockMvc
                .get()
                .uri(ControllerConstants.API_V1 + "/users/search")
                .param("name", dto.name());

        Assertions
                .assertThat(mvcRequest)
                    .hasStatusOk()
                    .hasContentType(MediaType.APPLICATION_JSON)
                .bodyJson()
                .convertTo(InstanceOfAssertFactories.set(UserSearchDto.class))
                    .hasSize(1)
                    .allMatch(dto::equals);
    }

    @Test
    void testSendWelcomeEmail() {
        MockMvcTester.MockMvcRequestBuilder mvcRequest = mockMvc
                .post()
                .uri(ControllerConstants.API_V1 + "/users/welcome-email")
                .param("userId", String.valueOf(1L));

        Assertions
                .assertThat(mvcRequest)
                .hasStatusOk();
    }

}