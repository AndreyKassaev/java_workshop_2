package com.kassaev.zd3;

// Способ 1: наследуемся от Thread
class MyThread extends Thread {
    @Override
    public void run() {
        System.out.println("Поток через наследование от Thread: " + Thread.currentThread().getName());
    }
}

// Способ 2: реализуем Runnable
class MyRunnable implements Runnable {
    @Override
    public void run() {
        System.out.println("Поток через интерфейс Runnable: " + Thread.currentThread().getName());
    }
}

public class ThreadDemo {
    public static void main(String[] args) {
        // === Способ 1 ===
        MyThread t1 = new MyThread();
        t1.start(); // запускаем поток

        // === Способ 2 ===
        MyRunnable task = new MyRunnable();
        Thread t2 = new Thread(task);
        t2.start(); // запускаем поток

        // Чтобы увидеть работу главного потока
        System.out.println("Главный поток: " + Thread.currentThread().getName());
    }
}
