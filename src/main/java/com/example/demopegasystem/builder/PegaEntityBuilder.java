package com.example.demopegasystem.builder;

import com.example.demopegasystem.annotations.PegaEntity;
import com.example.demopegasystem.config.PegaGeneratorConfig;
import com.example.demopegasystem.models.PegaFieldDefinition;
import com.example.demopegasystem.util.FileUtil;
import com.example.demopegasystem.util.PegaDynamicLoader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class PegaEntityBuilder {
    private final PegaGeneratorConfig config;

    @Autowired
    public PegaEntityBuilder(PegaGeneratorConfig config) {
        this.config = config;
    }

    public Class<?> generateEntity(String entityName, List<PegaFieldDefinition> fields) throws Exception {
        String baseDir = config.getBaseDir() + "models/";
        String packageName = config.getPackageName();

        File entityFile = new File(baseDir + entityName + ".java");
        if (entityFile.exists()) {
            throw new RuntimeException("Entity " + entityName + " already exists and the generation is skipping.");
        }

        String fieldLines = generateFields(fields);
        String constructorAllArgs = generateAllArgsConstructor(entityName, fields);
        String gettersAndSetters = generateGettersAndSetters(fields);
        String content = generateClassTemplate(entityName, packageName, fieldLines, constructorAllArgs, gettersAndSetters);

        FileUtil.writeToFile(entityFile.getAbsolutePath(), content);
        System.out.println("Pega Entity " + entityName + " generated successfully at " + entityFile.getAbsolutePath());
        return PegaDynamicLoader.compileAndLoad(baseDir, entityName, packageName);
    }

    private static String generateClassTemplate(String entityName, String packageName, String fieldLines, String constructorAllArgs, String gettersAndSetters) {
        return String.format("""
                        package %s;

                        import %s;

                        @PegaEntity
                        public class %s {
                            %s

                            public %s() { }

                            %s

                            %s
                        }
                        """,
                packageName,
                PegaEntity.class.getName(),
                entityName,
                fieldLines,
                entityName,
                constructorAllArgs,
                gettersAndSetters
        );
    }

    private static String generateGettersAndSetters(List<PegaFieldDefinition> fields) {
        return fields.stream()
                .map(f -> String.format("""
                        public %s get%s() {
                           return %s;
                        }
                        public void set%s(%s %s) {
                           this.%s = %s;
                        }
                        """,
                f.getFieldType().getJavaType(),
                capitalize(f.getFieldName()),
                f.getFieldName(),
                capitalize(f.getFieldName()),
                f.getFieldType().getJavaType(),
                f.getFieldName(),
                f.getFieldName(),
                f.getFieldName()
        )).collect(Collectors.joining("\n"));
    }

    private static String generateAllArgsConstructor(String entityName, List<PegaFieldDefinition> fields) {
        return String.format("    public %s(%s) {\n%s\n    }",
                entityName,
                fields.stream().map(f -> f.getFieldType().getJavaType() + " " + f.getFieldName())
                        .collect(Collectors.joining(", ")),
                fields.stream().map(f -> "        this." + f.getFieldName() + " = " + f.getFieldName() + ";")
                        .collect(Collectors.joining("\n"))
        );
    }

    private static String generateFields(List<PegaFieldDefinition> fields) {
        return fields.stream()
                .map(field -> String.format("    private %s %s;", field.getFieldType().getJavaType(), field.getFieldName()))
                .collect(Collectors.joining("\n"));
    }

    private static String capitalize(String s) {
        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }
}
