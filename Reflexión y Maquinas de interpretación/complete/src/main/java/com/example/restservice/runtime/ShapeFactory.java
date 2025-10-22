package com.example.restservice.runtime;

import com.example.restservice.domain.IShape;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;

public class ShapeFactory {
    private final ShapeRegistry registry;
    private final ObjectMapper mapper;

    public ShapeFactory(ShapeRegistry registry, ObjectMapper mapper) {
        this.registry = registry;
        this.mapper = mapper;
    }

    public IShape create(String type, Map<String, Object> params) {
        Class<? extends IShape> clazz = registry.resolve(type);
        if (clazz == null) throw new IllegalArgumentException("Unknown shape: " + type);
        return mapper.convertValue(params, clazz);
    }
}
