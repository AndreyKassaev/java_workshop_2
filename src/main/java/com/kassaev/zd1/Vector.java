package com.kassaev.zd1;

import java.util.Arrays;

public class Vector {
    private double[] coordinates;

    public Vector(int size) {
        coordinates = new double[size];
    }

    public Vector(double... coords) {
        coordinates = coords.clone();
    }

    public int size() {
        return coordinates.length;
    }

    public double get(int index) {
        return coordinates[index];
    }

    public void set(int index, double value) {
        coordinates[index] = value;
    }

    public double[] toArray() {
        return coordinates.clone();
    }

    @Override
    public String toString() {
        return Arrays.toString(coordinates);
    }
}
