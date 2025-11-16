package exceptions;

/**
 * Kastes når en spiller ikke findes i databasen.
 */
public class PlayerNotFoundException extends Exception {
    public PlayerNotFoundException(String message) {
        super(message);
    }
}
