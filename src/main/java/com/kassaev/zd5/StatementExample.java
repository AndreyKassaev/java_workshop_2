package com.kassaev.zd5;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StatementExample {
    private static final String URL = "jdbc:postgresql://localhost:5432/airline_db";
    private static final String USER = "java_workshop";
    private static final String PASSWORD = "java_workshop";

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = con.createStatement()) {

            System.out.println("Соединение установлено.");

            // 1 Вставка данных
            String insertSql = "INSERT INTO Passengers (first_name, last_name, email) " +
                    "VALUES ('Иван', 'Иванов', 'ivan@example.com')";
            int rowsInserted = stmt.executeUpdate(insertSql);
            System.out.println("Добавлено строк: " + rowsInserted);

            // 2 Обновление данных
            String updateSql = "UPDATE Passengers SET email='ivanov_new@example.com' " +
                    "WHERE first_name='Иван' AND last_name='Иванов'";
            int rowsUpdated = stmt.executeUpdate(updateSql);
            System.out.println("Обновлено строк: " + rowsUpdated);

            // 3 Выборка данных
            String selectSql = "SELECT id, first_name, last_name, email FROM Passengers";
            try (ResultSet rs = stmt.executeQuery(selectSql)) {
                System.out.println("Список пассажиров:");
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String firstName = rs.getString("first_name");
                    String lastName = rs.getString("last_name");
                    String email = rs.getString("email");
                    System.out.printf("ID=%d | %s %s | %s%n", id, firstName, lastName, email);
                }
            }

            // 4 Удаление данных
            String deleteSql = "DELETE FROM Passengers WHERE first_name='Иван' AND last_name='Иванов'";
            int rowsDeleted = stmt.executeUpdate(deleteSql);
            System.out.println("Удалено строк: " + rowsDeleted);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
