package exceptions;

/**
 * Kastes når et tal er negativt, hvor det ikke giver mening.
 * RuntimeException = unchecked, dvs. compileren tvinger os ikke til try-catch.
 */
public class NegativeAmountException extends RuntimeException {
    public NegativeAmountException(String message) {
        super(message);
    }
}
