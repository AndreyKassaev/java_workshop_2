package com.kassaev.zd1;

import java.io.Serializable;

public class LinkedListVector implements Serializable {
    private static final long serialVersionUID = 1L;

    private static class Node implements Serializable {
        private static final long serialVersionUID = 1L;
        double value;
        Node next;

        Node(double value) { this.value = value; }
    }

    private Node head;
    private int size;

    public LinkedListVector() {
        head = null;
        size = 0;
    }

    // Добавление в конец списка
    public void add(double value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) current = current.next;
            current.next = newNode;
        }
        size++;
    }

    // Получение значения по индексу
    public double get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        Node current = head;
        for (int i = 0; i < index; i++) current = current.next;
        return current.value;
    }

    public int size() { return size; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node current = head;
        while (current != null) {
            sb.append(current.value);
            if (current.next != null) sb.append(", ");
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }
}
