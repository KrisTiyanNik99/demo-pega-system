package com.example.demopegasystem.util;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileUtil {
    private static final String EXISTED_FILE = "File already exists, skipping write: ";
    private static final String WRITING_FILE = "Error writing file: ";

    public static void writeToFile(String filePath, String content) {
        File file = new File(filePath);
        if (file.exists()) {
            System.out.println(EXISTED_FILE + filePath);
            return;
        }

        file.getParentFile().mkdirs();
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(content);
        } catch (IOException e) {
            throw new RuntimeException(WRITING_FILE + filePath, e);
        }
    }
}
