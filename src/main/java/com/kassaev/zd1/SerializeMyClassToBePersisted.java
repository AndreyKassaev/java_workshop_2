package com.kassaev.zd1;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SerializeMyClassToBePersisted {
    public static void main(String[] args) {
        MyClassToBePersisted obj = new MyClassToBePersisted("Java Developer", "Group A");

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("myclass.ser"))) {
            oos.writeObject(obj);
            System.out.println("Объект успешно сериализован: " + obj);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}