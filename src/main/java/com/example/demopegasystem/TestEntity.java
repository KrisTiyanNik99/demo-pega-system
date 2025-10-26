package com.example.demopegasystem;

import com.example.demopegasystem.builder.PegaEntityBuilder;
import com.example.demopegasystem.models.PegaFieldDefinition;
import com.example.demopegasystem.models.PegaFieldType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TestEntity implements CommandLineRunner {
    private final PegaEntityBuilder builder;

    @Autowired
    public TestEntity(PegaEntityBuilder builder) {
        this.builder = builder;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("🔧 Starting entity generation test...");
        String className = "Kur";

        PegaEntityContext pegaEntityContext = new PegaEntityContext();
        Class<?> clazz = builder.generateEntity(className, List.of(
                new PegaFieldDefinition("length", PegaFieldType.DOUBLE),
                new PegaFieldDefinition("girth", PegaFieldType.DOUBLE),
                new PegaFieldDefinition("functionality", PegaFieldType.STRING),
                new PegaFieldDefinition("type", PegaFieldType.INTEGER),
                new PegaFieldDefinition("status", PegaFieldType.INTEGER)
        ));

        /* 
        * Когато се компилира и в после динамично зарежда даден клас с нов URLClassLoader, той:
        * се зарежда в отделен ClassLoader, различен от този на Spring Boot, следователно има собствено копие на
        * PegaEntity.class анотацията и при проверка "clazz.isAnnotationPresent(PegaEntity.class) връща false"
        */
        pegaEntityContext.registry(clazz);

        pegaEntityContext.getEntity(className);

        System.out.println("Entity generation complete.");
    }
}
