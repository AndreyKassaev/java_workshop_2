package com.kassaev.zd5;

import java.sql.*;

public class TicketBookingApp {
    private static final String URL = "jdbc:postgresql://127.0.0.1:5432/airline_db";
    private static final String USER = "java_workshop";
    private static final String PASSWORD = "java_workshop";

    public static void main(String[] args) throws ClassNotFoundException {
        Class.forName("org.postgresql.Driver");
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("Connected to PostgreSQL database!");

            // 1. Добавляем билет
            String insertSql = "INSERT INTO tickets (passenger_name, flight_number, seat) VALUES (?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                pstmt.setString(1, "Ivan Petrov");
                pstmt.setString(2, "SU123");
                pstmt.setString(3, "12A");
                pstmt.executeUpdate();
                System.out.println("Ticket booked successfully!");
            }

            // 2. Читаем билеты
            String selectSql = "SELECT id, passenger_name, flight_number, seat, purchase_date FROM tickets";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(selectSql)) {

                System.out.println("\n=== Purchased Tickets ===");
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String passenger = rs.getString("passenger_name");
                    String flight = rs.getString("flight_number");
                    String seat = rs.getString("seat");
                    Timestamp date = rs.getTimestamp("purchase_date");

                    System.out.printf("ID=%d | Passenger=%s | Flight=%s | Seat=%s | Date=%s%n",
                            id, passenger, flight, seat, date);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
