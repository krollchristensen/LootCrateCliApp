package exceptions;

/**
 * Kastes når en crate ikke findes i databasen.
 */
public class LootCrateNotFoundException extends Exception {
    public LootCrateNotFoundException(String message) {

        super(message);
    }
}
