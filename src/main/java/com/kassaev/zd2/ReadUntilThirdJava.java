package com.kassaev.zd2;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ReadUntilThirdJava {
    public static void main(String[] args) {
        Path filePath = Paths.get("java_doc.txt"); // путь к файлу

        int count = 0;                  // сколько раз встретилось слово "java"
        int lineNumber = 0;             // номер текущей строки
        String targetWord = "java";     // искомое слово

        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                System.out.println(line);  // выводим строку

                // разбиваем строку на слова
                String[] words = line.split("\\W+");
                for (String word : words) {
                    if (word.equalsIgnoreCase(targetWord)) {
                        count++;
                        if (count == 3) {
                            System.out.printf(
                                    "%nСлово \"%s\" встретилось в третий раз (строка №%d).%n",
                                    targetWord, lineNumber
                            );
                            return; // выходим из программы
                        }
                    }
                }
            }
            System.out.println("\nСлово 'java' встретилось менее трёх раз.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
