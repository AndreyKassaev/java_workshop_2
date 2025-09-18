package com.kassaev.zd3;

import java.util.Arrays;

public class ArrayVector implements Vector {
    private final double[] data;

    public ArrayVector(int size) {
        this.data = new double[size];
    }

    @Override
    public int size() {
        return data.length;
    }

    @Override
    public double get(int index) {
        return data[index];
    }

    @Override
    public void set(int index, double value) {
        data[index] = value;
    }

    @Override
    public String toString() {
        return Arrays.toString(data);
    }
}
