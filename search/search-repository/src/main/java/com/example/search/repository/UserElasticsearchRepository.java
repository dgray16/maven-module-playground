package com.example.search.repository;

import com.example.search.model.entity.ElasticsearchUser;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import java.util.List;

public interface UserElasticsearchRepository extends ElasticsearchRepository<ElasticsearchUser, Long> {

    List<ElasticsearchUser> findAllByName(final String name);

}
