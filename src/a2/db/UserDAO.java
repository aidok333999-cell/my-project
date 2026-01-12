package a2.db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    public void insertUser(User user) {
        String sql = "INSERT INTO users(name, email, age) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setInt(3, user.getAge());

            ps.executeUpdate();
            System.out.println("User inserted into database");

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    public List<String> getAllUsers() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT id, name, email, age FROM users";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("email") + " | " +
                                rs.getInt("age")
                );
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }

        return list;
    }
}
