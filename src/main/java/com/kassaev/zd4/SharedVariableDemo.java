package com.kassaev.zd4;

class MyThread extends Thread {
    private int i = 0; // поле объекта (живёт всё время жизни потока)

    @Override
    public void run() {
        for (int j = 0; j < 100; j++) {
            i++;
            System.out.println(getName() + " → i = " + i);
        }
    }
}

public class SharedVariableDemo {
    public static void main(String[] args) {
        Thread t1 = new MyThread();
        Thread t2 = new MyThread();

        t1.start();
        t2.start();
    }
}
