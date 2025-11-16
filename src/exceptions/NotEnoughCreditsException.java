package exceptions;

/**
 * Kastes når en spiller prøver at åbne en crate
 * uden at have nok credits.
 * Checked exception = vi SKAL tage stilling til den.
 */
public class NotEnoughCreditsException extends Exception {
    public NotEnoughCreditsException(String message) {
        super(message);
    }
}
