package com.example.search.repository.factory;

import com.example.search.model.entity.ElasticsearchUser;
import org.springframework.stereotype.Component;

@Component
public class ElasticUserEntityFactory extends ElasticEntityFactory<ElasticsearchUser> {

    @Override
    protected ElasticsearchUser entity() {
        ElasticsearchUser entity = new ElasticsearchUser();

        entity.setName("kotsjubailo");

        return entity;
    }
}
