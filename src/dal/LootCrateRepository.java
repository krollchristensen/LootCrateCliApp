package dal;

import exceptions.LootCrateNotFoundException;
import models.LootCrate;

import java.sql.*;

/**
 * LootCrateRepository taler med tabellen 'lootcrates'.
 */
public class LootCrateRepository {

    private final String url;
    private final String user;
    private final String password;

    public LootCrateRepository(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    public LootCrate findById(String id) throws LootCrateNotFoundException {
        String sql = "SELECT id, price FROM lootcrates WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String crateId = rs.getString("id");
                    int price = rs.getInt("price");
                    return new LootCrate(crateId, price);
                } else {
                    throw new LootCrateNotFoundException("Crate '" + id + "' blev ikke fundet");
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Databasefejl i findById", e);
        }
    }
}
