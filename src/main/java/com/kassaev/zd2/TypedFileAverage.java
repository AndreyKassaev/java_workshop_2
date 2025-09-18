package com.kassaev.zd2;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TypedFileAverage {
    public static void main(String[] args) {
        String fileName = "numbers.dat";

        // ===== 1. Записываем целые числа в файл =====
        int[] numbers = {10, 20, 30, 40, 50, 60, 70, 80};

        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(fileName))) {
            for (int num : numbers) {
                dos.writeInt(num); // пишем как int (типизировано)
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // ===== 2. Считываем числа =====
        List<Integer> intList = new ArrayList<>();
        List<Byte> byteList = new ArrayList<>();
        List<Float> floatList = new ArrayList<>();

        try (DataInputStream dis = new DataInputStream(new FileInputStream(fileName))) {
            while (dis.available() > 0) {
                int value = dis.readInt();
                intList.add(value);

                // преобразуем для расчётов других типов
                byteList.add((byte) value);
                floatList.add((float) value);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // ===== 3. Расчёты =====
        System.out.println("Считанные int: " + intList);
        System.out.println("Считанные byte: " + byteList);
        System.out.println("Считанные float: " + floatList);
        System.out.println("Количество чисел типа int: " + intList.size());

        int size = intList.size();

        // Вторая половина
        int startSecondHalf = size / 2;
        int endSecondHalf = size;
        double avgSecondHalf = recursiveAverage(intList, startSecondHalf, endSecondHalf);
        System.out.println("Среднее второй половины: " + avgSecondHalf);

        // Третья четверть
        int startThirdQuarter = size / 2;            // начиная с середины
        int endThirdQuarter = size * 3 / 4;          // до 3/4 размера
        double avgThirdQuarter = recursiveAverage(intList, startThirdQuarter, endThirdQuarter);
        System.out.println("Среднее третьей четверти: " + avgThirdQuarter);
    }

    // Рекурсивный метод подсчёта суммы элементов от start до end (не включая end)
    private static double recursiveSum(List<Integer> list, int start, int end) {
        if (start >= end) return 0;
        return list.get(start) + recursiveSum(list, start + 1, end);
    }

    // Рекурсивный метод подсчёта среднего
    private static double recursiveAverage(List<Integer> list, int start, int end) {
        int count = end - start;
        if (count <= 0) return Double.NaN; // защита от деления на ноль
        double sum = recursiveSum(list, start, end);
        return sum / count;
    }
}

