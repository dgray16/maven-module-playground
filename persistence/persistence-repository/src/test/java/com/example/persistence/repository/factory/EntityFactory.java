package com.example.persistence.repository.factory;

import com.example.persistence.model.base.AbstractIdentifiable;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.function.Consumer;

abstract class EntityFactory<E extends AbstractIdentifiable> {

    @Inject
    private EntityManager entityManager;

    @Inject
    private PlatformTransactionManager transactionManager;

    protected abstract E entity();

    public E create() {
        return create(_ -> {});
    }

    public E create(Consumer<E> consumer) {
        E entity = entity();
        consumer.accept(entity);

        TransactionTemplate tx = new TransactionTemplate(transactionManager);
        tx.executeWithoutResult(s -> entityManager.persist(entity));

        return entity;
    }

}
