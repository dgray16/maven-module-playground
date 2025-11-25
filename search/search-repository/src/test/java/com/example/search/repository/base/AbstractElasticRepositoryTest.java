package com.example.search.repository.base;

import com.example.common.test.BaseElasticsearchContainer;
import com.example.search.model.base.ElasticAbstractIdentifiable;
import com.example.search.repository.factory.ElasticUserEntityFactory;
import org.junit.jupiter.api.AfterEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.test.context.ContextConfiguration;
import org.testcontainers.elasticsearch.ElasticsearchContainer;

import java.lang.reflect.ParameterizedType;

@SpringBootTest
@ContextConfiguration(classes = ElasticRepositoryTestConfiguration.class)
public abstract class AbstractElasticRepositoryTest<E extends ElasticAbstractIdentifiable> {

    @ServiceConnection
    private static final ElasticsearchContainer CONTAINER = BaseElasticsearchContainer.container();

    private final Class<? extends ElasticAbstractIdentifiable> entityType;

    @Autowired
    protected ElasticUserEntityFactory userEntityFactory;

    @Autowired
    private ElasticsearchOperations elasticsearchOperations;

    protected AbstractElasticRepositoryTest() {
        ParameterizedType type = (ParameterizedType) getClass().getGenericSuperclass();
        this.entityType = (Class<? extends ElasticAbstractIdentifiable>) type.getActualTypeArguments()[0];
    }

    @AfterEach
    void tearDownMethod() {
        elasticsearchOperations.indexOps(entityType).delete();
    }

    protected void refresh() {
        elasticsearchOperations.indexOps(entityType).refresh();
    }

}
