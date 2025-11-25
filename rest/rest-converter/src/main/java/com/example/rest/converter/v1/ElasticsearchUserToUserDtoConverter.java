package com.example.rest.converter.v1;

import com.example.rest.data.v1.dto.UserSearchDto;
import com.example.search.model.entity.ElasticsearchUser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class ElasticsearchUserToUserDtoConverter implements Converter<ElasticsearchUser, UserSearchDto> {

    private static final Logger LOG = LoggerFactory.getLogger(ElasticsearchUserToUserDtoConverter.class);

    @Override
    public UserSearchDto convert(final ElasticsearchUser entity) {
        LOG.debug("About to run convert for {} id={}", entity.getClass().getSimpleName(), entity.getId());
        return new UserSearchDto(entity.getId(), entity.getName());
    }
}
