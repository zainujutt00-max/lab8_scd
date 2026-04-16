package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MessageManager {
    public void sendMessage(Friend f, Message m) {
        String query = "INSERT INTO inbox(friend_name, message, date) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, f.getName());
            ps.setString(2, m.getMessage());
            ps.setTimestamp(3, new java.sql.Timestamp(m.getDate().getTime()));
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to save message.", e);
        }
    }

    public List<String> readMessages() {
        List<String> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "SELECT friend_name, message, date FROM inbox ORDER BY date"
             );
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(
                    rs.getString("friend_name") + " : " +
                    rs.getString("message") + " (" +
                    rs.getTimestamp("date") + ")"
                );
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to load messages.", e);
        }

        return list;
    }
}
