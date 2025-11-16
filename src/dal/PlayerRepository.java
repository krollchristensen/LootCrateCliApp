package dal;

import exceptions.PlayerNotFoundException;
import models.Player;

import java.sql.*;

/**
 * PlayerRepository taler direkte med tabellen 'players'.
 * Den ved, hvordan man:
 *  - finder en spiller
 *  - opretter en spiller
 *  - opdaterer credits
 */
public class PlayerRepository {

    private final String url;
    private final String user;
    private final String password;

    public PlayerRepository(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    public Player findByUsername(String username) throws PlayerNotFoundException {
        String sql = "SELECT username, credits FROM players WHERE username = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String uname = rs.getString("username");
                    int credits = rs.getInt("credits");
                    return new Player(uname, credits);
                } else {
                    throw new PlayerNotFoundException("Spiller '" + username + "' blev ikke fundet");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            throw new RuntimeException("Databasefejl i findByUsername", e);
        }
    }

    public void addPlayer(Player player) {
        String sql = "INSERT INTO players (username, credits) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, player.getUsername());
            stmt.setInt(2, player.getCredits());
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Databasefejl i addPlayer", e);
        }
    }

    public void updatePlayerCredits(String username, int newCredits) {
        String sql = "UPDATE players SET credits = ? WHERE username = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, newCredits);
            stmt.setString(2, username);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Databasefejl i updatePlayerCredits", e);
        }
    }
}
