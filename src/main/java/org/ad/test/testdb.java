package org.ad.test;

import java.sql.Connection;
import java.sql.DriverManager;

public class testdb {
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/ad?useSSL=false", "root", "admin")) {

            if (conn != null) {
                System.out.println("Database connection successful!");
            } else {
                System.out.println("Connection returned null!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}