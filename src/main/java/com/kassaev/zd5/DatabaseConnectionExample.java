package com.kassaev.zd5;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnectionExample {

    // Параметры подключения
    private static final String URL = "jdbc:postgresql://127.0.0.1:5432/airline_db";
    private static final String USER = "java_workshop";
    private static final String PASSWORD = "java_workshop";

    public static void main(String[] args) {
        Connection connection = null;

        try {
            // Устанавливаем соединение
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Соединение с базой данных установлено!");

        } catch (SQLException e) {
            // Ошибка подключения
            System.err.println("Ошибка подключения к базе данных:");
            e.printStackTrace();

        } finally {
            // Закрываем соединение
            if (connection != null) {
                try {
                    connection.close();
                    System.out.println("Соединение закрыто.");
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
