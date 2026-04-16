package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FriendManager {
    public void addFriend(Friend f) {
        String query = """
            INSERT INTO friends(name, contact, email)
            VALUES (?, ?, ?)
            ON DUPLICATE KEY UPDATE
                contact = VALUES(contact),
                email = VALUES(email)
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, f.getName());
            ps.setString(2, f.getContact());
            ps.setString(3, f.getEmail());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to save friend.", e);
        }
    }

    public List<Friend> getAllFriends() {
        List<Friend> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT name, contact, email FROM friends ORDER BY name");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Friend(
                    rs.getString("name"),
                    rs.getString("contact"),
                    rs.getString("email")
                ));
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to load friends.", e);
        }
        return list;
    }

    public boolean exists(String name) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "SELECT 1 FROM friends WHERE LOWER(name) = LOWER(?) LIMIT 1"
             )) {
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to check friend existence.", e);
        }
    }
}
