package models;

/**
 * Player er en simpel modelklasse.
 * Den svarer til én række i tabellen 'players'.
 */
public class Player {

    private String username;
    private int credits;

    public Player(String username, int credits) {
        this.username = username;
        this.credits = credits;
    }

    public String getUsername() {
        return username;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    @Override
    public String toString() {
        return "Player{" +
                "username='" + username + '\'' +
                ", credits=" + credits +
                '}';
    }
}
