package com.example.restservice.runtime;

import com.example.restservice.domain.IShape;
import groovy.lang.GroovyClassLoader;
import org.springframework.stereotype.Service;

@Service
public class GroovyPluginService {
    private final ShapeRegistry registry;

    public GroovyPluginService(ShapeRegistry registry) {
        this.registry = registry;
    }

    public String load(String groovySource) throws Exception {
        try (GroovyClassLoader gcl = new GroovyClassLoader()) {
            Class<?> clazz = gcl.parseClass(groovySource);
            if (!IShape.class.isAssignableFrom(clazz)) {
                throw new IllegalArgumentException("Class must implement IShape");
            }
            @SuppressWarnings("unchecked")
            Class<? extends IShape> shapeClass = (Class<? extends IShape>) clazz;
            String key = shapeClass.getSimpleName();
            registry.register(key, shapeClass);
            return key;
        }
    }
}
