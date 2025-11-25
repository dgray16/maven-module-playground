package com.example.search.model.entity;

import com.example.search.model.base.ElasticAbstractIdentifiable;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

@Document(indexName = "users")
public class ElasticsearchUser extends ElasticAbstractIdentifiable {

    @Field(type = FieldType.Text)
    private String name;

    public String getName() {
        return name;
    }

    public void setName(final String name) {
        this.name = name;
    }
}
