package com.example.persistence.service.base;

import com.example.persistence.model.base.AbstractIdentifiable;
import jakarta.inject.Inject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

public abstract class AbstractDbService<E extends AbstractIdentifiable> {

    @Inject
    private JpaRepository<E, Long> repository;

    @Transactional(propagation = Propagation.MANDATORY)
    public E reference(long id) {
        return repository.getReferenceById(id);
    }

    @Transactional(propagation = Propagation.MANDATORY)
    public void remove(long id) {
        repository.deleteById(id);
    }

}
