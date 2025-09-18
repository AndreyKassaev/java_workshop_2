package com.kassaev.zd5;

import java.sql.*;
import java.util.Scanner;

public class TicketManager {

    private static final String URL = "jdbc:postgresql://127.0.0.1:5432/airline_db";
    private static final String USER = "java_workshop";
    private static final String PASSWORD = "java_workshop";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Connected to PostgreSQL. Ticket Manager started.");

            while (true) {
                System.out.println("\nChoose action:");
                System.out.println("1. Add ticket");
                System.out.println("2. Update ticket");
                System.out.println("3. Delete ticket");
                System.out.println("4. Search tickets");
                System.out.println("5. Exit");

                int choice = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (choice) {
                    case 1 -> addTicket(conn, scanner);
                    case 2 -> updateTicket(conn, scanner);
                    case 3 -> deleteTicket(conn, scanner);
                    case 4 -> searchTickets(conn, scanner);
                    case 5 -> {
                        System.out.println("Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void addTicket(Connection conn, Scanner scanner) throws SQLException {
        System.out.print("Passenger name: ");
        String name = scanner.nextLine();
        System.out.print("Flight number: ");
        String flight = scanner.nextLine();
        System.out.print("Seat: ");
        String seat = scanner.nextLine();

        String sql = "INSERT INTO tickets (passenger_name, flight_number, seat) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, flight);
            pstmt.setString(3, seat);
            pstmt.executeUpdate();
            System.out.println("Ticket added.");
        }
    }

    private static void updateTicket(Connection conn, Scanner scanner) throws SQLException {
        System.out.print("Ticket ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("New passenger name: ");
        String name = scanner.nextLine();
        System.out.print("New flight number: ");
        String flight = scanner.nextLine();
        System.out.print("New seat: ");
        String seat = scanner.nextLine();

        String sql = "UPDATE tickets SET passenger_name=?, flight_number=?, seat=? WHERE id=?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, flight);
            pstmt.setString(3, seat);
            pstmt.setInt(4, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Ticket updated.");
            } else {
                System.out.println("Ticket not found.");
            }
        }
    }

    private static void deleteTicket(Connection conn, Scanner scanner) throws SQLException {
        System.out.print("Ticket ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        String sql = "DELETE FROM tickets WHERE id=?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Ticket deleted.");
            } else {
                System.out.println("Ticket not found.");
            }
        }
    }

    private static void searchTickets(Connection conn, Scanner scanner) throws SQLException {
        System.out.print("Enter flight number to search: ");
        String flight = scanner.nextLine();

        String sql = "SELECT * FROM tickets WHERE flight_number=?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, flight);
            try (ResultSet rs = pstmt.executeQuery()) {
                System.out.println("\nResults:");
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String passenger = rs.getString("passenger_name");
                    String seat = rs.getString("seat");
                    Timestamp date = rs.getTimestamp("purchase_date");
                    System.out.printf("ID=%d | Passenger=%s | Flight=%s | Seat=%s | Date=%s%n",
                            id, passenger, flight, seat, date);
                }
            }
        }
    }
}
