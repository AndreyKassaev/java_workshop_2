package com.kassaev.zd2;

import java.nio.file.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;


public class ShowOwnCode {
    public static void main(String[] args) {
        try {
            // 1. Определяем текущий каталог
            Path currentDir = Paths.get("").toAbsolutePath();
            System.out.println("Текущий каталог: " + currentDir);

            // 2. Имя класса/файла
            String className = ShowOwnCode.class.getSimpleName();
            String fileName = className + ".java";

            // 3. Каталог src (предположим стандартную структуру)
            Path srcDir = currentDir.resolve("src");
            System.out.println("Каталог src: " + srcDir);

            // 4. Ищем файл рекурсивно
            Optional<Path> foundFile = Files.walk(srcDir)
                    .filter(Files::isRegularFile)
                    .filter(p -> p.getFileName().toString().equals(fileName))
                    .findFirst();

            if (foundFile.isPresent()) {
                Path filePath = foundFile.get();
                System.out.println("Файл найден: " + filePath);

                // 5. Читаем и выводим содержимое
                List<String> lines = Files.readAllLines(filePath, StandardCharsets.UTF_8);
                System.out.println("\n=== Содержимое файла " + fileName + " ===");
                lines.forEach(System.out::println);
            } else {
                System.out.println("Файл " + fileName + " не найден в каталоге src и вложенных директориях.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
