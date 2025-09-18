package com.kassaev.zd5;

import java.sql.*;

public class FlightDatabaseExample {

    private static final String URL = "jdbc:postgresql://127.0.0.1:5432/airline_db";
    private static final String USER = "java_workshop";
    private static final String PASSWORD = "java_workshop";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("Connected to PostgreSQL!");

            // Добавление пассажира через PreparedStatement
            String sql = "INSERT INTO Passengers (first_name, last_name, email) VALUES (?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, "Ivan");
                pstmt.setString(2, "Petrov");
                pstmt.setString(3, "ivan.petrov@example.com");
                pstmt.executeUpdate();
                System.out.println("Passenger added successfully!");
            }

            // Добавление аэропорта
            sql = "INSERT INTO Airports (name, city, country) VALUES (?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, "Sheremetyevo");
                pstmt.setString(2, "Moscow");
                pstmt.setString(3, "Russia");
                pstmt.executeUpdate();
                System.out.println("Airport added successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
