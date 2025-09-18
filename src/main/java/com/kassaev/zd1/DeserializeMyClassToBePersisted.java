package com.kassaev.zd1;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeserializeMyClassToBePersisted {
    public static void main(String[] args) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("myclass.ser"))) {
            MyClassToBePersisted obj = (MyClassToBePersisted) ois.readObject();
            System.out.println("Объект успешно десериализован: " + obj);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}