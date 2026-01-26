package dao;

import models.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemberDAO {
    private String url = "jdbc:postgresql://localhost:5432/gym_db";
    private String user = "postgres"; // Keep as postgres
    private String pass = "lolitour123"; // Your updated password

    public void add(String name, int age, double fee, String trainer) {
        String sql = "INSERT INTO members (name, age, fee, trainer) VALUES (?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(url, user, pass);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setInt(2, age);
            pstmt.setDouble(3, fee);
            pstmt.setString(4, trainer);
            pstmt.executeUpdate();
            System.out.println("Member saved to database!");
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public List<Member> getAll() {
        List<Member> list = new ArrayList<>();
        String sql = "SELECT * FROM members";
        try (Connection conn = DriverManager.getConnection(url, user, pass);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new PremiumMember(
                        rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getDouble("fee"), rs.getString("trainer")
                ));
            }
        } catch (Exception e) {
            System.out.println("Fetch Error: " + e.getMessage());
        }
        return list;
    }

    public void delete(int id) {
        String sql = "DELETE FROM members WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(url, user, pass);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Member> search(String name) {
        List<Member> results = new ArrayList<>();
        String sql = "SELECT * FROM members WHERE name ILIKE ?";
        try (Connection conn = DriverManager.getConnection(url, user, pass);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "%" + name + "%");
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                results.add(new PremiumMember(
                        rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getDouble("fee"), rs.getString("trainer")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return results;
    }
}