package com.kassaev.zd1;

import java.io.*;

import static com.kassaev.zd1.Vectors.*;
import static com.kassaev.zd1.Vectors.inputVector;
import static com.kassaev.zd1.Vectors.outputVector;

public class Demo {

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        testVectorsMath();
        testVectorsStream();
        testArrayAndLinkedListVectors();
    }

    private static void testArrayAndLinkedListVectors() throws IOException, ClassNotFoundException {
        ArrayVector arrayVector = new ArrayVector(new double[]{1.0, 2.0, 3.0});
        LinkedListVector linkedVector = new LinkedListVector();
        linkedVector.add(4.0);
        linkedVector.add(5.0);
        linkedVector.add(6.0);

        // ===== Сериализация ArrayVector =====
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("arrayVector.ser"));
        oos.writeObject(arrayVector);
        oos.close();

        // ===== Десериализация ArrayVector =====
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("arrayVector.ser"));
        ArrayVector readArrayVector = (ArrayVector) ois.readObject();
        ois.close();

        System.out.println("Исходный ArrayVector: " + arrayVector);
        System.out.println("Прочитанный ArrayVector: " + readArrayVector);

        // ===== Сериализация LinkedListVector =====
        ObjectOutputStream oos2 = new ObjectOutputStream(new FileOutputStream("linkedVector.ser"));
        oos2.writeObject(linkedVector);
        oos2.close();

        // ===== Десериализация LinkedListVector =====
        ObjectInputStream ois2 = new ObjectInputStream(new FileInputStream("linkedVector.ser"));
        LinkedListVector readLinkedVector = (LinkedListVector) ois2.readObject();
        ois2.close();

        System.out.println("Исходный LinkedListVector: " + linkedVector);
        System.out.println("Прочитанный LinkedListVector: " + readLinkedVector);
    }

    private static void testVectorsMath() {
        Vector v1 = new Vector(1, 2, 3);
        Vector v2 = new Vector(4, 5, 6);

        Vector scaled = multiplyByScalar(v1, 2);
        Vector sum = add(v1, v2);
        double dot = dotProduct(v1, v2);

        System.out.println("Умножение на скаляр: " + java.util.Arrays.toString(scaled.toArray()));
        System.out.println("Сложение: " + java.util.Arrays.toString(sum.toArray()));
        System.out.println("Скалярное произведение: " + dot);
    }

    private static void testVectorsStream() throws IOException {
        testVectorsStreamSys();
        testVectorsStreamFile();
    }

    private static void testVectorsStreamFile() throws IOException {
        Vector v = new Vector(4.0, 5.0, 6.0);
        System.out.println('\n' + "=== Files ===");

        // Запись и чтение через байтовый поток
        FileOutputStream fos = new FileOutputStream("vector.bin");
        Vectors.outputVector(v, fos);
        fos.close();

        FileInputStream fis = new FileInputStream("vector.bin");
        Vector readFromBin = Vectors.inputVector(fis);
        fis.close();
        System.out.println("Прочитано из бинарного файла: " + readFromBin);

        // Запись и чтение через символьный поток
        FileWriter fw = new FileWriter("vector.txt");
        Vectors.writeVector(v, fw);
        fw.close();

        FileReader fr = new FileReader("vector.txt");
        Vector readFromTxt = Vectors.readVector(fr);
        fr.close();
        System.out.println("Прочитано из текстового файла: " + readFromTxt);
    }

    private static void testVectorsStreamSys() throws IOException {
        Vector v = new Vector(1.0, 2.0, 3.0);
        System.out.println("=== System in/out ===");

        // ===== Символьные потоки =====
        System.out.println("=== Символьные потоки ===");
        System.out.println("Введите вектор (размерность и координаты через пробел):");
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        Vector fromConsole = Vectors.readVector(reader);
        System.out.print("Вы ввели: ");
        Vectors.writeVector(fromConsole, new OutputStreamWriter(System.out));

        // ===== Байтовые потоки =====
        System.out.println("=== Байтовые потоки ===");
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        outputVector(v, baos);
        ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
        Vector readV1 = inputVector(bais);
        System.out.println("Прочитанный вектор: " + readV1);
    }
}
