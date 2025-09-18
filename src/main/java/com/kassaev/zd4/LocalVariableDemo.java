package com.kassaev.zd4;

class MyRunnable implements Runnable {
    @Override
    public void run() {
        int i = 0; // локальная переменная (живет только внутри метода run)
        for (int j = 0; j < 100; j++) {
            i++;
            System.out.println(Thread.currentThread().getName() + " → i = " + i);
        }
    }
}

public class LocalVariableDemo {
    public static void main(String[] args) {
        Thread t1 = new Thread(new MyRunnable(), "T1");
        Thread t2 = new Thread(new MyRunnable(), "T2");

        t1.start();
        t2.start();
    }
}
