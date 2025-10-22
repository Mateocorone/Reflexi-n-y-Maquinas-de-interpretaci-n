package com.example.restservice.runtime;

import com.example.restservice.domain.IShape;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ShapeRegistry {
    private final Map<String, Class<? extends IShape>> types = new ConcurrentHashMap<>();

    public void register(String name, Class<? extends IShape> clazz) {
        types.put(name.toLowerCase(), clazz);
    }
    public Class<? extends IShape> resolve(String name) {
        return types.get(name.toLowerCase());
    }
}
