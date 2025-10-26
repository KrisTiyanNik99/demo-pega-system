package com.example.demopegasystem.util;

import javax.tools.JavaCompiler;
import javax.tools.ToolProvider;
import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;

public class PegaDynamicLoader {
    public static Class<?> compileAndLoad(String baseDir, String className, String packageName) throws Exception {
        String javaFilePath = baseDir + className + ".java";
        File javaFile = new File(javaFilePath);

        // Компилираните файлове ще се пазят в models/compiled/
        File outputDir = new File(baseDir + "../compiled/");
        if (!outputDir.exists()) {
            outputDir.mkdirs();
        }

        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) {
            throw new IllegalStateException("No system Java compiler found! Are you running a JRE instead of a JDK?");
        }


        // Добавяме параметър -d <outputDir> към компилатора
        int result = compiler.run(null, null, null,
                "-d", outputDir.toString(),
                javaFile.getPath()
        );
        if (result != 0) {
            throw new RuntimeException("Compilation failed for file: " + javaFilePath);
        } 

        String fullClassName = packageName + "." + className;

        // Когато имаме URLClassLoader, му казваме да използва текущия classloader като parent (тоест този на Spring).
        // Така ще вижда @PegaEntity от същия класов контекст като Spring-а.
        URLClassLoader loader = new URLClassLoader(new URL[]{outputDir.toURI().toURL()},
                Thread.currentThread().getContextClassLoader());
        return  loader.loadClass(fullClassName);
    }
}
