package com.kassaev.zd3;

public class SyncVectorDemo {
    public static void main(String[] args) {
        Vector v = new ArrayVector(3);
        v.set(0, 1.0);
        v.set(1, 2.0);
        v.set(2, 3.0);

        Vector syncV = Vectors.synchronizedVector(v);

        // Потокобезопасные вызовы
        System.out.println("Size: " + syncV.size());
        System.out.println("Vector: " + syncV);
    }
}
