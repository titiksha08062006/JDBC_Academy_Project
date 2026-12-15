
package com.techforge.jdbc;
import java.sql.Connection;
import java.sql.*;
import java.math.BigDecimal;

public class CourseDAO {

    // Display all courses
    public void displayAll() {

        String sql = "SELECT * FROM courses ORDER BY course_id";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("COURSE ID | COURSE NAME | DESCRIPTION | CLASS | FEE");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("course_id") + " | " +
                    rs.getString("course_name") + " | " +
                    rs.getString("description") + " | " +
                    rs.getString("class_name") + " | " +
                    rs.getBigDecimal("fee")
                );
            }

        } catch (SQLException e) {
            StudentDAO.error(e);
        }
    }

    // Add course with description and class name
    public void add(int id, String name, String description,
                    String className, double fee) {

        String sql = "INSERT INTO courses " +
            "(course_id, course_name, description, class_name, fee) " +
            "VALUES (?, ?, ?, ?, ?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, description);
            ps.setString(4, className);
            ps.setBigDecimal(5, BigDecimal.valueOf(fee));

            System.out.println(
                ps.executeUpdate() + " course inserted successfully."
            );

        } catch (SQLException e) {
            StudentDAO.error(e);
        }
    }

    // Update course fee
    public void updateFee(int id, double fee) {

        String sql = "UPDATE courses SET fee=? WHERE course_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setBigDecimal(1, BigDecimal.valueOf(fee));
            ps.setInt(2, id);

            System.out.println(ps.executeUpdate() + " course updated.");

        } catch (SQLException e) {
            StudentDAO.error(e);
        }
    }

    // Delete course
    public void delete(int id) {

        String sql = "DELETE FROM courses WHERE course_id=?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);

            System.out.println(ps.executeUpdate() + " course deleted.");

        } catch (SQLException e) {
            StudentDAO.error(e);
        }
    }
}
