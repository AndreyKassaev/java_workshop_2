package com.kassaev.zd1;

import java.io.*;

public class Vectors {

// ======== Базовые операции линейной алгебры над векторами ========

    // Умножение вектора на скаляр
    public static Vector multiplyByScalar(Vector v, double scalar) {
        double[] result = new double[v.size()];
        for (int i = 0; i < v.size(); i++) {
            result[i] = v.get(i) * scalar;
        }
        return new Vector(result);
    }

    // Сложение двух векторов
    public static Vector add(Vector v1, Vector v2) {
        if (v1.size() != v2.size())
            throw new IllegalArgumentException("Размеры векторов должны совпадать");
        double[] result = new double[v1.size()];
        for (int i = 0; i < v1.size(); i++) {
            result[i] = v1.get(i) + v2.get(i);
        }
        return new Vector(result);
    }

    // Скалярное произведение двух векторов
    public static double dotProduct(Vector v1, Vector v2) {
        if (v1.size() != v2.size())
            throw new IllegalArgumentException("Размеры векторов должны совпадать");
        double result = 0;
        for (int i = 0; i < v1.size(); i++) {
            result += v1.get(i) * v2.get(i);
        }
        return result;
    }

// ======== Потоковые методы ========

    // Запись вектора в байтовый поток
    public static void outputVector(Vector v, OutputStream out) throws IOException {
        DataOutputStream dos = new DataOutputStream(out);
        dos.writeInt(v.size());
        for (int i = 0; i < v.size(); i++) {
            dos.writeDouble(v.get(i));
        }
        dos.flush();
    }

    // Чтение вектора из байтового потока
    public static Vector inputVector(InputStream in) throws IOException {
        DataInputStream dis = new DataInputStream(in);
        int size = dis.readInt();
        double[] coords = new double[size];
        for (int i = 0; i < size; i++) {
            coords[i] = dis.readDouble();
        }
        return new Vector(coords);
    }

    // Запись вектора в символьный поток
    public static void writeVector(Vector v, Writer out) throws IOException {
        BufferedWriter bw = new BufferedWriter(out);
        bw.write(Integer.toString(v.size()));
        for (int i = 0; i < v.size(); i++) {
            bw.write(" " + v.get(i));
        }
        bw.newLine();
        bw.flush();
    }

    // Чтение вектора из символьного потока
    public static Vector readVector(Reader in) throws IOException {
        StreamTokenizer tokenizer = new StreamTokenizer(in);
        tokenizer.parseNumbers();
        tokenizer.eolIsSignificant(true);

        if (tokenizer.nextToken() != StreamTokenizer.TT_NUMBER)
            throw new IOException("Ожидается размерность вектора");
        int size = (int) tokenizer.nval;
        double[] coords = new double[size];
        for (int i = 0; i < size; i++) {
            if (tokenizer.nextToken() != StreamTokenizer.TT_NUMBER)
                throw new IOException("Недостаточно координат вектора");
            coords[i] = tokenizer.nval;
        }
        return new Vector(coords);
    }
}
