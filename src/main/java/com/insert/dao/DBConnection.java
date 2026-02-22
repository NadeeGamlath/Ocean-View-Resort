package com.insert.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	public static Connection getConnection() {
        Connection connection = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/ocean_view_resort?useSSL=false&serverTimezone=UTC";
            String user = "root";
            String password = "1234";

            connection = DriverManager.getConnection(url, user, password);
            System.out.println("✅ New DB connection created");

        } catch (Exception e) {
            System.out.println("❌ DB connection error");
            e.printStackTrace();
        }

        return connection;
    }
}
