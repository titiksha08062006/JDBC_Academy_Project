package com.techforge.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class VehicalDAO {

    // 1. Display all vehicles
    public void displayAll() {

        String sql = "SELECT * FROM vehical";

        try (Connection c = Main .getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.printf("",
                    "ID", "BRAND", "CHASSIS NO", "TOTAL CHALANS",
                    "CHALAN CATEGORY", "CATEGORY AMT", "TOTAL AMT",
                    "OWNER", "MOBILE");

            while (rs.next()) {
                System.out.printf("",
                        rs.getInt("vehical_id"),
                        rs.getString("brand"),
                        rs.getInt("Chais_No"),
                        rs.getInt("total_no_of_chalans"),
                        rs.getString("chalan_catgoy"),
                        rs.getInt("chalanCtogy_amt"),
                        rs.getInt("Total_amt"),
                        rs.getString("vehical_owner"),
                        rs.getString("mobNo"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2. Add vehicle
    public void add(int id, String brand, int chassisNo,
                    int totalChalans, String category,
                    int categoryAmt, int totalAmt,
                    String owner, String mobile) {

        String sql = "INSERT INTO vehical VALUES(?,?,?,?,?,?,?,?,?)";

        try (Connection c = Main .getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, brand);
            ps.setInt(3, chassisNo);
            ps.setInt(4, totalChalans);
            ps.setString(5, category);
            ps.setInt(6, categoryAmt);
            ps.setInt(7, totalAmt);
            ps.setString(8, owner);
            ps.setString(9, mobile);

            System.out.println(ps.executeUpdate() + " vehicle row(s) inserted.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3. Update total amount
    public void updateTotalAmount(int id, int totalAmt) {

        String sql = "UPDATE vehical SET Total_amt=? WHERE vehical_id=?";

        try (Connection c = Main.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, totalAmt);
            ps.setInt(2, id);

            System.out.println(ps.executeUpdate() + " vehicle row(s) updated.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4. Delete vehicle
    public void delete(int id) {

        String sql = "DELETE FROM vehical WHERE vehical_id=?";

        try (Connection c = Main .getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);

            System.out.println(ps.executeUpdate() + " vehicle row(s) deleted.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}