package com.example.rest.converter.v1;

import com.example.rest.data.v1.dto.UserSearchDto;
import com.example.search.model.entity.ElasticsearchUser;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ElasticsearchUserToUserDtoConverterTest {

    private final ElasticsearchUserToUserDtoConverter converter = new ElasticsearchUserToUserDtoConverter();

    @Test
    void testConvert() {
        ElasticsearchUser entity = new ElasticsearchUser();
        entity.setId(0L);
        entity.setName("Vyshnevetskyi");

        UserSearchDto actual = converter.convert(entity);

        Assertions.assertEquals(entity.getId(), actual.id());
        Assertions.assertEquals(entity.getName(), actual.name());
    }

}