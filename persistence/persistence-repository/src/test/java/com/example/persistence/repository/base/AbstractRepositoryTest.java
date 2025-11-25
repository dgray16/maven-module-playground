package com.example.persistence.repository.base;

import com.example.common.test.BasePostgresqlContainer;
import com.example.persistence.repository.factory.OrderEntityFactory;
import com.example.persistence.repository.factory.UserEntityFactory;
import jakarta.inject.Inject;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.test.context.ContextConfiguration;
import org.testcontainers.containers.PostgreSQLContainer;

@DataJpaTest(properties = "spring.jpa.generate-ddl=true")
@ContextConfiguration(classes = RepositoryTestConfiguration.class)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public abstract class AbstractRepositoryTest {

    @ServiceConnection
    private static final PostgreSQLContainer<?> CONTAINER = BasePostgresqlContainer.container();

    @Inject
    protected UserEntityFactory userEntityFactory;

    @Inject
    protected OrderEntityFactory orderEntityFactory;

}
