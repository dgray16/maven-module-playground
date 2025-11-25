package com.example.rest.service;

import com.example.common.mail.EmailType;
import com.example.common.mail.SendEmailCommand;
import com.example.persistence.model.entity.Order;
import com.example.persistence.model.entity.User;
import com.example.persistence.service.UserDbService;
import com.example.rest.converter.v1.ElasticsearchUserToUserDtoConverter;
import com.example.rest.converter.v1.UserToUserDtoConverter;
import com.example.rest.data.v1.dto.UserDto;
import com.example.rest.data.v1.dto.UserSearchDto;
import com.example.rest.service.base.AbstractRestServiceTest;
import com.example.search.model.entity.ElasticsearchUser;
import com.example.search.service.UserElasticsearchService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.context.ApplicationEventPublisher;

import java.lang.invoke.MethodHandles;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

class UserRestServiceTest extends AbstractRestServiceTest {

    private final UserDbService userDbService = Mockito.mock(UserDbService.class);
    private final UserElasticsearchService userElasticsearchService = Mockito.mock(UserElasticsearchService.class);
    private final ApplicationEventPublisher applicationEventPublisher = Mockito.mock(ApplicationEventPublisher.class);

    private final UserRestService userRestService = new UserRestService(userDbService, userElasticsearchService, applicationEventPublisher);

    @Test
    void testGetUserByName() throws IllegalAccessException, NoSuchFieldException {
        User user = new User();
        user.setName("Palisa");
        user.setId(0L);

        Order order = new Order();
        order.setId(1L);

        MethodHandles
                .privateLookupIn(User.class, MethodHandles.lookup())
                .findVarHandle(User.class, "orders", Set.class)
                .set(user, Set.of(order));

        super.setupMethod(userRestService, Set.of(new UserToUserDtoConverter()));
        Mockito.when(userDbService.getUserByName(user.getName())).thenReturn(user);

        // Null
        Assertions.assertNull(userRestService.getUserByName(null));

        // Not null
        UserDto actual = userRestService.getUserByName(user.getName());
        Assertions.assertEquals(user.getId(), actual.id());
    }

    @Test
    void testSearchUsersByName() {
        ElasticsearchUser entity = new ElasticsearchUser();
        entity.setId(1L);
        entity.setName("Obolenskyi");

        super.setupMethod(userRestService, Set.of(new ElasticsearchUserToUserDtoConverter()));
        Mockito.when(userElasticsearchService.findUsersByName(entity.getName())).thenReturn(List.of(entity));

        // Null
        Assertions.assertTrue(userRestService.searchUsersByName(null).isEmpty());

        // Non existing
        Assertions.assertTrue(userRestService.searchUsersByName("test").isEmpty());

        // Existing
        Set<UserSearchDto> actual = userRestService.searchUsersByName(entity.getName());
        Assertions.assertEquals(Set.of(new UserSearchDto(entity.getId(), entity.getName())), actual);
    }

    @Test
    void testSendWelcomeEmail() {
        User user = new User();
        user.setId(1L);
        user.setName("Krotevych");
        Mockito.when(userDbService.reference(user.getId())).thenReturn(user);

        userRestService.sendWelcomeEmail(user.getId());

        Consumer<SendEmailCommand> consumer = see -> {
            Assertions.assertEquals(user.getName() + "test.com", see.getRecipient());
            Assertions.assertEquals(EmailType.WELCOME, see.getType());
        };

        Mockito
                .verify(applicationEventPublisher)
                .publishEvent(Mockito.assertArg(consumer));
        Mockito.verifyNoMoreInteractions(applicationEventPublisher);
    }

}