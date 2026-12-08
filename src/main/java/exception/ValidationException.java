package exception;

/**
 * Custom exception for validation errors in the Travel Management System.
 *
 * <p>This exception is thrown when user input validation fails during
 * registration or authentication processes.</p>
 */
public class ValidationException extends Exception {

    /**
     * Creates a ValidationException with a detail message.
     *
     * @param message the detail message explaining the validation error
     */
    public ValidationException(String message) {
        super(message);
    }

    /**
     * Creates a ValidationException with a detail message and a cause.
     *
     * @param message the detail message explaining the validation error
     * @param cause the cause of the exception
     */
    public ValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}
