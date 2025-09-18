package com.kassaev.zd4;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ConditionExample {
    // === Глобальные данные ===
    private static int count = 0;
    private static final int TARGET = 5;

    // === Мьютекс и условная переменная ===
    private static final Lock lock = new ReentrantLock();
    private static final Condition condition = lock.newCondition();

    // === Поток A ===
    static class ThreadA extends Thread {
        @Override
        public void run() {
            lock.lock();
            try {
                while (count < TARGET) {
                    System.out.println("ThreadA: waiting, count = " + count);
                    // блокирующее ожидание, мьютекс отпускается
                    condition.await();
                }
                // проснулись — мьютекс снова заблокирован
                System.out.println("ThreadA: condition met! count = " + count);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                lock.unlock();
            }
        }
    }

    // === Поток B ===
    static class ThreadB extends Thread {
        @Override
        public void run() {
            try {
                for (int i = 0; i < 10; i++) {
                    lock.lock();
                    try {
                        count++;
                        System.out.println("ThreadB: incremented count to " + count);

                        if (count >= TARGET) {
                            System.out.println("ThreadB: signaling ThreadA...");
                            condition.signal(); // разбудить поток A
                        }
                    } finally {
                        lock.unlock();
                    }
                    Thread.sleep(500); // имитация работы
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) {
        ThreadA threadA = new ThreadA();
        ThreadB threadB = new ThreadB();

        threadA.start();
        threadB.start();
    }
}
