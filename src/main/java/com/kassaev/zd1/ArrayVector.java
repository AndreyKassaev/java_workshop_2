package com.kassaev.zd1;

import java.io.Serializable;
import java.util.Arrays;

public class ArrayVector implements Serializable {
    private static final long serialVersionUID = 1L;

    private double[] data;

    public ArrayVector(double[] values) {
        this.data = Arrays.copyOf(values, values.length);
    }

    public ArrayVector(int size) {
        this.data = new double[size];
    }

    public int size() {
        return data.length;
    }

    public double get(int index) {
        return data[index];
    }

    public void set(int index, double value) {
        data[index] = value;
    }

    @Override
    public String toString() {
        return Arrays.toString(data);
    }
}