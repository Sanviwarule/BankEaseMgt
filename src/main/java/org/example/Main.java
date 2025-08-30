package com.BankEasMgt;

import java.sql.*;
import java.util.Scanner;

public class Main {
    private static final String URL = "jdbc:mysql://localhost:3306/bankease";
    private static final String USER = "root";  // change if needed
    private static final String PASS = "Sanvi@123"; // change if needed

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
            System.out.println("✅ Connected to MySQL");

            while (true) {
                System.out.println("\n--- BankEase Main Menu ---");
                System.out.println("1. User Login");
                System.out.println("2. User Registration");
                System.out.println("3. Admin Login");
                System.out.println("4. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                if (choice == 1) {
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    PreparedStatement ps = conn.prepareStatement(
                            "INSERT INTO accounts (name, balance) VALUES (?, ?)");
                    ps.setString(1, name);
                    ps.setDouble(2, balance);
                    ps.executeUpdate();
                    System.out.println("✅ Account Created!");
                } else if (choice == 2) {
                    Statement st = conn.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM accounts");
                    while (rs.next()) {
                        System.out.println(rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getDouble("balance"));
                    }

                }else if (choice == 3) {
                    Statement st = conn.createStatement();
                    ResultSet rs = st.executeQuery("SELECT * FROM accounts");
                    while (rs.next()) {
                        System.out.println(rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getDouble("balance"));
                    }

                }
                else {
                    System.out.println("👋 Exiting...");
                    break;
                }
            }
        } catch (SQLException e) {
            //e.printStackTrace();
        }
    }
}
