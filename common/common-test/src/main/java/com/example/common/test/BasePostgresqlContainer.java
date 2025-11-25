package com.example.common.test;

import com.github.dockerjava.api.command.CreateContainerCmd;
import org.testcontainers.containers.PostgreSQLContainer;

import java.util.UUID;
import java.util.function.Consumer;

public final class BasePostgresqlContainer {

    /* 100 MB */
    public static final long MEMORY = 100L * 1024L * 1024L;

    private BasePostgresqlContainer() {}

    public static PostgreSQLContainer<?> container() {
        Consumer<CreateContainerCmd> consumer = ccc -> ccc
                .withName("postgrestql-local-" + UUID.randomUUID().toString().substring(0, 8))
                .getHostConfig()
                .withMemory(MEMORY)
                .withCpuCount(1L);

        return new PostgreSQLContainer<>("postgres:18.1-alpine")
                .withCreateContainerCmdModifier(consumer);
    }

}
