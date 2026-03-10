package com.example;

import java.sql.*;

public class MainAppp {

    private static final String URL = "jdbc:mysql://localhost:3306/employee_db";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {

                System.out.println("Connected to Database!\n");

                // ==========================
                // INSERT (3 rows)
                // ==========================
                String insertSQL = "INSERT INTO employee(name, email, salary) VALUES (?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(insertSQL)) {

                    insertEmployee(ps, "Ram", "ram@gmail.com", 60000);
                    insertEmployee(ps, "Nam", "nam@gmail.com", 55000);
                    insertEmployee(ps, "Shyam", "shyam@gmail.com", 70000);
                }

                System.out.println("3 Employees Inserted!\n");

                // ==========================
                // READ
                // ==========================
                System.out.println("All Employees After Insert:");
                printEmployees(conn);

                // ==========================
                // UPDATE
                // ==========================
                String updateSQL = "UPDATE employee SET salary=? WHERE name=?";
                try (PreparedStatement updatePs = conn.prepareStatement(updateSQL)) {

                    updatePs.setDouble(1, 80000);
                    updatePs.setString(2, "Ram");

                    int rows = updatePs.executeUpdate();
                    System.out.println("\nRows Updated: " + rows);
                }

                System.out.println("\nAll Employees After Update:");
                printEmployees(conn);

                // ==========================
                // DELETE
                // ==========================
                String deleteSQL = "DELETE FROM employee WHERE name=?";
                try (PreparedStatement deletePs = conn.prepareStatement(deleteSQL)) {

                    deletePs.setString(1, "Nam");

                    int rows = deletePs.executeUpdate();
                    System.out.println("\nRows Deleted: " + rows);
                }

                System.out.println("\nAll Employees After Delete:");
                printEmployees(conn);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Insert helper method
    private static void insertEmployee(PreparedStatement ps, String name, String email, double salary) throws SQLException {
        ps.setString(1, name);
        ps.setString(2, email);
        ps.setDouble(3, salary);
        ps.executeUpdate();
    }

    // Print employees
    public static void printEmployees(Connection conn) throws SQLException {

        String selectSQL = "SELECT * FROM employee";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(selectSQL)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("email") + " | " +
                        rs.getDouble("salary"));
            }
        }
    }
}