package dao;

import models.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemberDAO {
    private String url = "jdbc:postgresql://localhost:5432/gym_db";
    private String user = "postgres";
    private String pass = "lolitour123";


    private List<Member> fetchFromDB(String sql, String param) {
        List<Member> list = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url, user, pass);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            if (param != null) pstmt.setString(1, param);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(new PremiumMember(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getDouble("fee"),
                        rs.getString("trainer")
                ));
            }
        } catch (Exception e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return list;
    }

    // 1. ADD
    public void add(String name, int age, double fee, String trainer) {
        String sql = "INSERT INTO members (name, age, fee, trainer) VALUES (?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(url, user, pass);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setInt(2, age);
            pstmt.setDouble(3, fee);
            pstmt.setString(4, trainer);
            pstmt.executeUpdate();
            System.out.println("✅ Saved successfully!");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // 2. GET ALL
    public List<Member> getAll() {
        return fetchFromDB("SELECT * FROM members ORDER BY id", null);
    }

    // 3. GET REGULAR ONLY
    public List<Member> getRegularOnly() {
        // Обычные те, у кого в поле тренер написано 'None'
        return fetchFromDB("SELECT * FROM members WHERE trainer = 'None' OR trainer IS NULL ORDER BY id", null);
    }

    // 4. GET PREMIUM ONLY
    public List<Member> getPremiumOnly() {
        // Премиум те, у кого есть имя тренера
        return fetchFromDB("SELECT * FROM members WHERE trainer != 'None' AND trainer IS NOT NULL ORDER BY id", null);
    }

    // 5. UPDATE
    public void update(int id, String name, int age, double fee, String trainer) {
        String sql = "UPDATE members SET name=?, age=?, fee=?, trainer=? WHERE id=?";
        try (Connection conn = DriverManager.getConnection(url, user, pass);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setInt(2, age);
            pstmt.setDouble(3, fee);
            pstmt.setString(4, trainer);
            pstmt.setInt(5, id);
            pstmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // 6. DELETE
    public void delete(int id) {
        try (Connection conn = DriverManager.getConnection(url, user, pass);
             PreparedStatement pstmt = conn.prepareStatement("DELETE FROM members WHERE id = ?")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // 7. SEARCH BY NAME
    public List<Member> search(String name) {
        return fetchFromDB("SELECT * FROM members WHERE name ILIKE ?", "%" + name + "%");
    }

    // 8. SEARCH BY TRAINER
    public List<Member> searchByTrainer(String trainerName) {
        return fetchFromDB("SELECT * FROM members WHERE trainer ILIKE ?", "%" + trainerName + "%");
    }
}