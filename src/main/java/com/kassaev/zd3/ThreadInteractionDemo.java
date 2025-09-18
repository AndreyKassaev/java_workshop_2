package com.kassaev.zd3;

import java.util.Vector;
import java.util.Random;

class SharedBuffer {
    private final Vector<Double> buffer;
    private int writePos = 0;
    private int readPos = 0;
    private final int size;

    public SharedBuffer(int size) {
        this.size = size;
        buffer = new Vector<>(size);
        for (int i = 0; i < size; i++) {
            buffer.add(0.0); // изначально все нули
        }
    }

    // записываем в позицию
    public synchronized void write(double value) throws InterruptedException {
        while (buffer.get(writePos) != 0.0) {
            wait(); // ждём пока ячейка не будет прочитана
        }
        buffer.set(writePos, value);
        System.out.printf("Write: %.2f to position %d%n", value, writePos);
        writePos++;
        notifyAll();
    }

    // читаем из позиции
    public synchronized double read() throws InterruptedException {
        while (buffer.get(readPos) == 0.0) {
            wait(); // ждём пока что-то не запишут
        }
        double value = buffer.get(readPos);
        System.out.printf("Read: %.2f from position %d%n", value, readPos);
        readPos++;
        notifyAll();
        return value;
    }

    public int getSize() {
        return size;
    }

    public boolean isWriteComplete() {
        return writePos >= size;
    }

    public boolean isReadComplete() {
        return readPos >= size;
    }
}

// Поток-писатель
class WriterThread extends Thread {
    private final SharedBuffer buffer;
    private final Random random = new Random();

    public WriterThread(SharedBuffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < buffer.getSize(); i++) {
                double value = 50 + random.nextDouble() * 50; // случайное число [50..100)
                buffer.write(value);
                Thread.sleep(100); // имитация задержки
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

// Поток-читатель
class ReaderThread extends Thread {
    private final SharedBuffer buffer;

    public ReaderThread(SharedBuffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < buffer.getSize(); i++) {
                buffer.read();
                Thread.sleep(150); // имитация задержки
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

// Главный класс
public class ThreadInteractionDemo {
    public static void main(String[] args) {
        SharedBuffer buffer = new SharedBuffer(5); // общий вектор длиной 5

        WriterThread writer = new WriterThread(buffer);
        ReaderThread reader = new ReaderThread(buffer);

        // Можно попробовать разные приоритеты
        writer.setPriority(Thread.MAX_PRIORITY);
        reader.setPriority(Thread.MIN_PRIORITY);

        writer.start();
        reader.start();
    }
}

