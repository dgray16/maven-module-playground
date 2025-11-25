package com.example.search.repository.factory;

import com.example.search.model.base.ElasticAbstractIdentifiable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;

import java.util.function.Consumer;

public abstract class ElasticEntityFactory<E extends ElasticAbstractIdentifiable> {

    @Autowired
    private ElasticsearchOperations operations;

    protected abstract E entity();

    public E create() {
        return create(_ -> {});
    }

    public E create(Consumer<E> consumer) {
        E entity = entity();
        consumer.accept(entity);
        operations.save(entity);
        return entity;
    }

}
