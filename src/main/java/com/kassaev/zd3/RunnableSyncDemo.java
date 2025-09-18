package com.kassaev.zd3;

import java.util.Random;

class Coordinator {
    private boolean writeTurn = true; // true → пишем, false → читаем
    private final double[] buffer;

    public Coordinator(int size) {
        this.buffer = new double[size];
    }

    public synchronized void write(double value, int pos) throws InterruptedException {
        while (!writeTurn) {
            wait(); // ждём пока не придёт очередь писать
        }
        buffer[pos] = value;
        System.out.printf("Write: %.2f to position %d%n", value, pos);

        writeTurn = false; // теперь очередь читать
        notifyAll();
    }

    public synchronized void read(int pos) throws InterruptedException {
        while (writeTurn) {
            wait(); // ждём пока не придёт очередь читать
        }
        double value = buffer[pos];
        System.out.printf("Read: %.2f from position %d%n", value, pos);

        writeTurn = true; // теперь очередь писать
        notifyAll();
    }
}

class WriterTask implements Runnable {
    private final Coordinator coord;
    private final Random random = new Random();
    private final int count;

    public WriterTask(Coordinator coord, int count) {
        this.coord = coord;
        this.count = count;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < count; i++) {
                double value = 10 + random.nextDouble() * 90; // случайное число
                coord.write(value, i);
                Thread.sleep(100); // имитация работы
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class ReaderTask implements Runnable {
    private final Coordinator coord;
    private final int count;

    public ReaderTask(Coordinator coord, int count) {
        this.coord = coord;
        this.count = count;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < count; i++) {
                coord.read(i);
                Thread.sleep(150); // имитация работы
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

public class RunnableSyncDemo {
    public static void main(String[] args) {
        int operations = 5;
        Coordinator coord = new Coordinator(operations);

        Thread writer = new Thread(new WriterTask(coord, operations));
        Thread reader = new Thread(new ReaderTask(coord, operations));

        writer.start();
        reader.start();
    }
}
