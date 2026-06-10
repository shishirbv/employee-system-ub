package com.company.ems;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/employee_db",
                "root",
                "your_password"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}
