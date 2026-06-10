package com.company.ems;

import java.sql.*;
import java.util.Scanner;

public class EmployeeApp {

    static Connection conn = DBConnection.getConnection();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: addEmployee(); break;
                case 2: viewEmployees(); break;
                case 3: updateEmployee(); break;
                case 4: deleteEmployee(); break;
                case 5: System.exit(0);
            }
        }
    }

    static void addEmployee() {
        try {
            System.out.print("Name: ");
            String name = sc.next();

            System.out.print("Role: ");
            String role = sc.next();

            System.out.print("Salary: ");
            double salary = sc.nextDouble();

            String sql = "INSERT INTO employees(name, role, salary) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, role);
            ps.setDouble(3, salary);
            ps.executeUpdate();

            System.out.println("Employee Added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void viewEmployees() {
        try {
            ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM employees");
            while (rs.next()) {
                System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getDouble(4));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void updateEmployee() {
        try {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();

            System.out.print("New Role: ");
            String role = sc.next();

            String sql = "UPDATE employees SET role=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, role);
            ps.setInt(2, id);
            ps.executeUpdate();

            System.out.println("Updated!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void deleteEmployee() {
        try {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM employees WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Deleted!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
