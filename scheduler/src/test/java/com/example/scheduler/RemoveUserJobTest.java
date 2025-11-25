package com.example.scheduler;

import com.example.persistence.model.entity.User;
import com.example.persistence.service.UserDbService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.stream.Stream;

class RemoveUserJobTest {

    private final UserDbService userDbService = Mockito.mock(UserDbService.class);
    private final RemoveUserJob job = new RemoveUserJob(userDbService);

    @Test
    void testRemoveUsers_Empty() {
        Mockito.when(userDbService.getInactive()).thenReturn(Stream.empty());

        job.removeUsers();

        Mockito.verify(userDbService).getInactive();
        Mockito.verifyNoMoreInteractions(userDbService);
    }

    @Test
    void testRemoveUsers_NotEmpty() {
        User user = new User();
        user.setId(2L);
        Mockito.when(userDbService.getInactive()).thenReturn(Stream.of(user));

        job.removeUsers();

        Mockito.verify(userDbService).getInactive();
        Mockito.verify(userDbService).remove(user.getId());
        Mockito.verifyNoMoreInteractions(userDbService);
    }

}