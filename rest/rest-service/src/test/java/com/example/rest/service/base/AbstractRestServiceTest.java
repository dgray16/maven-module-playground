package com.example.rest.service.base;

import org.springframework.core.convert.ConversionService;
import org.springframework.core.convert.converter.Converter;
import org.springframework.core.convert.support.GenericConversionService;

import java.lang.invoke.MethodHandles;
import java.util.Set;

public abstract class AbstractRestServiceTest {

    protected final ConversionService conversionService = new GenericConversionService();

    protected void setupMethod(Object service, Set<Converter<?, ?>> converters) {
        GenericConversionService genericService = ((GenericConversionService) conversionService);
        converters.forEach(genericService::addConverter);

        try {
            MethodHandles
                    .privateLookupIn(service.getClass(), MethodHandles.lookup())
                    .findVarHandle(service.getClass(), "conversionService", ConversionService.class)
                    .set(service, conversionService);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }
}
