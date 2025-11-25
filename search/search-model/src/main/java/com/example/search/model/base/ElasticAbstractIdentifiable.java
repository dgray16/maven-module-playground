package com.example.search.model.base;

import org.springframework.data.annotation.Id;

public abstract class ElasticAbstractIdentifiable {

    @Id
    private long id;

    public long getId() {
        return id;
    }

    public void setId(final long id) {
        this.id = id;
    }
}
