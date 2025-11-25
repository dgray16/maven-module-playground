package com.example.rest.controller.v1;

import com.example.rest.controller.ControllerConstants;
import com.example.rest.data.v1.dto.UserDto;
import com.example.rest.data.v1.dto.UserSearchDto;
import com.example.rest.service.UserRestService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping(value = ControllerConstants.API_V1 + "/users")
class UserController {

    private static final Logger LOG = LoggerFactory.getLogger(UserController.class);

    private final UserRestService userRestService;

    UserController(final UserRestService userRestService) {
        this.userRestService = userRestService;
    }

    @GetMapping(value = "one-by-name", produces = MediaType.APPLICATION_JSON_VALUE)
    UserDto getUserByName(@Valid @RequestParam(name = "name") final @NotBlank @Size(max = 30) String name) {
        LOG.trace("About to get user by name={}", name);
        return userRestService.getUserByName(name);
    }

    @GetMapping(value = "search", produces = MediaType.APPLICATION_JSON_VALUE)
    Set<UserSearchDto> searchUsersByName(@Valid @RequestParam(name = "name") final @NotBlank @Size(max = 30) String name) {
        LOG.trace("About to search users by name={}", name);
        return userRestService.searchUsersByName(name);
    }

    @PostMapping(value = "welcome-email")
    void sendWelcomeEmail(@Valid @RequestParam(name = "userId") @Positive final long id) {
        LOG.trace("About to send welcome email for user id={}", id);
        userRestService.sendWelcomeEmail(id);
    }

}
