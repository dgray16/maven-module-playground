package com.example.common.test;

import com.github.dockerjava.api.command.CreateContainerCmd;
import org.testcontainers.containers.GenericContainer;

import java.util.UUID;
import java.util.function.Consumer;

public final class BaseMailhogContainer {

    /* 100 MB */
    public static final long MEMORY = 100L * 1024L * 1024L;

    private BaseMailhogContainer() {}

    public static GenericContainer<?> container() {
        Consumer<CreateContainerCmd> consumer = ccc -> ccc
                .withName("mailhog-local-" + UUID.randomUUID().toString().substring(0, 8))
                .getHostConfig()
                .withMemory(MEMORY)
                .withCpuCount(1L);

        return new GenericContainer<>("mailhog/mailhog:v1.0.1")
                .withExposedPorts(1025, 8025)
                .withCreateContainerCmdModifier(consumer);
    }

}
