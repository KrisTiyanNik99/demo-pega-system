package com.example.demopegasystem;

import com.example.demopegasystem.annotations.PegaEntity;
import org.springframework.stereotype.Component;
import org.yaml.snakeyaml.constructor.Constructor;

import java.util.HashMap;
import java.util.Map;

@Component
public class PegaEntityContext {
    private static final String NOT_PEGA_ENTITY = "This is not pega entity. The class dont have @PegaEntity annotation";
    private static final String PEGA_ENTITY_EXIST = "This is pega entity is already registered";
    private static final String PEGA_ENTITY_NOT_EXIST = "Such Pega entity does not exist";

    private final Map<String, Class<?>> pegaClasses = new HashMap<>();

    public void registry(Class<?> clazz) {
        if (pegaClasses.containsKey(clazz.getSimpleName())) {
            System.out.println(PEGA_ENTITY_EXIST);
            return;
        }

        if (!clazz.isAnnotationPresent(PegaEntity.class)) {
            System.out.println(NOT_PEGA_ENTITY);
            return;
        }

        pegaClasses.put(clazz.getSimpleName(), clazz);
    }

    public Object getEntity(String name) {
        if (!pegaClasses.containsKey(name)) {
            throw new RuntimeException(PEGA_ENTITY_NOT_EXIST);
        }

        try {
            return pegaClasses.get(name)
                    .getDeclaredConstructor()
                    .newInstance();
        }catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
