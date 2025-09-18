package com.kassaev.zd4;

import java.io.*;
import java.nio.file.*;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class MultiThreadFileAnalyzer {
    private static final BlockingQueue<String> queue = new LinkedBlockingQueue<>();
    private static final String POISON_PILL = "__END__";
    private static final String PATTERN = "class";

    static class ReaderThread extends Thread {
        private final Path file;

        ReaderThread(Path file) {
            this.file = file;
        }

        @Override
        public void run() {
            try (BufferedReader br = Files.newBufferedReader(file)) {
                String line;
                while ((line = br.readLine()) != null) {
                    queue.put(line);
                }
                queue.put(POISON_PILL);
            } catch (IOException | InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    static class AnalyzerThread extends Thread {
        @Override
        public void run() {
            try {
                while (true) {
                    String line = queue.take();
                    if (line.equals(POISON_PILL)) break;
                    if (line.contains(PATTERN)) {
                        System.out.println("Found pattern: " + line);
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) throws IOException {
        // Получаем имя класса
        Class<?> clazz = MultiThreadFileAnalyzer.class;
        String className = clazz.getSimpleName();
        String packageName = clazz.getPackage().getName();

        // Преобразуем пакет в путь
        String packagePath = packageName.replace('.', '/');

        // Формируем полный путь к файлу
        Path current = Paths.get("").toAbsolutePath();
        Path source = current.resolve("src/main/java/" + packagePath + "/" + className + ".java");

        System.out.println("Reading file: " + source);

        Thread reader = new ReaderThread(source);
        Thread analyzer = new AnalyzerThread();

        reader.start();
        analyzer.start();
    }
}
