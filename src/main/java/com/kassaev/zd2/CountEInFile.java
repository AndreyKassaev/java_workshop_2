package com.kassaev.zd2;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CountEInFile {
    public static void main(String[] args) {
        Path filePath = Paths.get("java_doc.txt");
        char targetChar = 'e';

        int count = 0;

        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            int c;
            while ((c = reader.read()) != -1) {
                if (c == targetChar) {
                    count++;
                }
            }
            System.out.printf(
                    "Символ '%c' встречается в файле \"%s\" %d раз(а).%n",
                    targetChar, filePath.getFileName(), count
            );
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
