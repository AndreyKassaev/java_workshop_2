package com.kassaev.zd3;

public class Vectors {
    public static Vector synchronizedVector(Vector vector) {
        return new SynchronizedVector(vector);
    }
}
