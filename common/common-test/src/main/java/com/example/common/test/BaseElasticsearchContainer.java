package com.example.common.test;

import com.github.dockerjava.api.command.CreateContainerCmd;
import org.testcontainers.elasticsearch.ElasticsearchContainer;

import java.util.UUID;
import java.util.function.Consumer;

public final class BaseElasticsearchContainer {

    /* 800 MB */
    public static final long MEMORY = 800L * 1024L * 1024L;

    private BaseElasticsearchContainer() {}

    public static ElasticsearchContainer container() {
        Consumer<CreateContainerCmd> consumer = ccc -> ccc
                .withName("elasticsearch-local-" + UUID.randomUUID().toString().substring(0, 8))
                .getHostConfig()
                .withMemory(MEMORY)
                .withCpuCount(1L);

        return new ElasticsearchContainer("elasticsearch:9.2.1")
                .withEnv("ES_JAVA_OPTS", "-Xms512m -Xmx768m")
                .withEnv("xpack.security.enabled", Boolean.FALSE.toString())
                .withCreateContainerCmdModifier(consumer);
    }

}
