package com.kassaev.zd4;

import java.util.Random;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class MultiProducerConsumer {

    private static final int N = 5; // размер буфера
    private static final int K = 2; // количество производителей
    private static final int M = 3; // количество потребителей

    private static final BlockingQueue<Integer> buffer = new ArrayBlockingQueue<>(N);
    private static final int POISON_PILL = Integer.MIN_VALUE; // специальный маркер завершения

    static class Producer implements Runnable {
        private final Random random = new Random();
        private final int id;

        Producer(int id) {
            this.id = id;
        }

        @Override
        public void run() {
            try {
                for (int i = 0; i < 10; i++) {
                    int value = random.nextInt(100);
                    buffer.put(value);
                    System.out.printf("Producer-%d wrote: %d%n", id, value);
                    Thread.sleep(100 + random.nextInt(100)); // производитель медленнее
                }
                System.out.printf("Producer-%d finished%n", id);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    static class Consumer implements Runnable {
        private final int id;

        Consumer(int id) {
            this.id = id;
        }

        @Override
        public void run() {
            try {
                while (true) {
                    Integer value = buffer.take();
                    if (value.equals(POISON_PILL)) {
                        System.out.printf("Consumer-%d received POISON_PILL, terminating%n", id);
                        break; // выход из цикла
                    }
                    System.out.printf("Consumer-%d read: %d%n", id, value);
                    Thread.sleep(10 + new Random().nextInt(50)); // потребитель быстрее
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread[] producers = new Thread[K];
        Thread[] consumers = new Thread[M];

        // Запуск потребителей
        for (int i = 0; i < M; i++) {
            consumers[i] = new Thread(new Consumer(i + 1));
            consumers[i].start();
        }

        // Запуск производителей
        for (int i = 0; i < K; i++) {
            producers[i] = new Thread(new Producer(i + 1));
            producers[i].start();
        }

        // Ждём завершения производителей
        for (Thread producer : producers) {
            producer.join();
        }

        // Кладём POISON_PILL для каждого потребителя
        for (int i = 0; i < M; i++) {
            buffer.put(POISON_PILL);
        }

        // Ждём завершения потребителей
        for (Thread consumer : consumers) {
            consumer.join();
        }

        System.out.println("All producers and consumers finished.");
    }
}
