package chatapp.manager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.DBConnection;

public class StoreManager {
    public void addStore(String name) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("INSERT INTO store(name) VALUES(?)")) {
            ps.setString(1, name);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to save store.", e);
        }
    }

    public void addMobile(Mobile m) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement storeCheck = con.prepareStatement("SELECT 1 FROM store WHERE id = ?")) {
            storeCheck.setInt(1, m.getStoreId());
            try (ResultSet rs = storeCheck.executeQuery()) {
                if (!rs.next()) {
                    throw new IllegalArgumentException("Store ID does not exist.");
                }
            }

            try (PreparedStatement ps = con.prepareStatement(
                "INSERT INTO mobile(name, price, store_id) VALUES (?, ?, ?)"
            )) {
                ps.setString(1, m.getName());
                ps.setDouble(2, m.getPrice());
                ps.setInt(3, m.getStoreId());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to save mobile.", e);
        }
    }

    public void showAllMobiles() {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("""
                 SELECT mobile.name, mobile.price, store.name AS store_name
                 FROM mobile
                 JOIN store ON mobile.store_id = store.id
                 ORDER BY mobile.id
                 """);
             ResultSet rs = ps.executeQuery()) {
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(
                    rs.getString("name") + " - " +
                    rs.getDouble("price") + " (Store: " + rs.getString("store_name") + ")"
                );
            }
            if (!found) {
                System.out.println("No mobiles found.");
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to load mobiles.", e);
        }
    }

    public void showHighestPrice() {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("""
                 SELECT name, price
                 FROM mobile
                 ORDER BY price DESC
                 LIMIT 1
                 """);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                System.out.println("Highest Price Mobile: " +
                    rs.getString("name") + " - " + rs.getDouble("price"));
            } else {
                System.out.println("No mobiles found.");
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to load highest price mobile.", e);
        }
    }
}
