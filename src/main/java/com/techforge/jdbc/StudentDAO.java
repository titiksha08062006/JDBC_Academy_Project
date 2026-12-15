
package com.techforge.jdbc;

import java.sql.*;
import java.sql.Connection;
public class StudentDAO {

    // Display all students
   
public void displayAll() {

    try (Connection c = DBConnection.getConnection()) {

        System.out.println("Database: " + c.getCatalog());

        ResultSet tables = c.getMetaData().getTables(
            c.getCatalog(), null, "%", new String[]{"TABLE"}
        );

        System.out.println("Tables visible to Java:");

        while (tables.next()) {
            System.out.println(tables.getString("TABLE_NAME"));
        }

        String sql = "SELECT * FROM students ORDER BY student_id";

        try (PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    rs.getInt("student_id") + " | " +
                    rs.getString("full_name") + " | " +
                    rs.getString("email") + " | " +
                    rs.getInt("age") + " | " +
                    rs.getString("course") + " | " +
                    rs.getString("interested_subject")
                );
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}


    // Add student with interested subject
    public void add(int id, String name, String email,
                    int age, String course, String subject) {

        String sql = "INSERT INTO students " +
            "(student_id, full_name, email, age, course, interested_subject) " +
            "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setInt(4, age);
            ps.setString(5, course);
            ps.setString(6, subject);

            System.out.println(
                ps.executeUpdate() + " student inserted successfully."
            );

        } catch (SQLException e) {
            error(e);
        }
    }

    // Update student's course
    public void updateCourse(int id, String course) {

        String sql = "UPDATE students SET course=? WHERE student_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, course);
            ps.setInt(2, id);

            System.out.println(ps.executeUpdate() + " student updated.");

        } catch (SQLException e) {
            error(e);
        }
    }

    // Delete student
    public void delete(int id) {

        String sql = "DELETE FROM students WHERE student_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);

            System.out.println(ps.executeUpdate() + " student deleted.");

        } catch (SQLException e) {
            error(e);
        }
    }

    // Fetch students whose course fees are greater than 5000
    public void displayStudentsWithFeesAbove5000() {

        String sql =
            "SELECT s.student_id, s.full_name, s.course, " +
            "s.interested_subject, c.fee " +
            "FROM students s " +
            "INNER JOIN courses c " +
            "ON s.course = c.course_name " +
            "WHERE c.fee > 5000";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\nSTUDENTS WITH COURSE FEES ABOVE 5000");

            while (rs.next()) {

                System.out.println(
                    rs.getInt("student_id") + " | " +
                    rs.getString("full_name") + " | " +
                    rs.getString("course") + " | " +
                    rs.getString("interested_subject") + " | " +
                    rs.getBigDecimal("fee")
                );
            }

        } catch (SQLException e) {
            error(e);
        }
    }

    // Handle SQL errors
    static void error(SQLException e) {
        System.out.println("SQL Error: " + e.getMessage());
    }
}
