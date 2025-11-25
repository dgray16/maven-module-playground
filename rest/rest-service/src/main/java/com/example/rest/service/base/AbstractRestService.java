package com.example.rest.service.base;

import jakarta.inject.Inject;
import org.springframework.core.convert.ConversionService;

public abstract class AbstractRestService {

    @Inject
    protected ConversionService conversionService;

}
