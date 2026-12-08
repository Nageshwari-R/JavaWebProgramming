package exception;

/**
 * Enhanced validation service for user authentication and registration.
 *
 * <p>This Phase 2 class provides validation methods that throw exceptions
 * instead of returning boolean values, enabling better error handling and
 * structured exception management.</p>
 */
public class AuthenticationValidator {

    /**
     * Validates that a username meets the required criteria.
     *
     * <p>Requirements:
     * <ul>
     * <li>Username cannot be null</li>
     * <li>Username cannot be empty</li>
     * <li>Username must contain at least 5 characters</li>
     * </ul>
     * </p>
     *
     * @param username the username to validate
     * @throws ValidationException if the username does not meet the requirements
     */
    public static void validateUsername(String username) throws ValidationException {
        if (username == null) {
            throw new ValidationException("Username cannot be null.");
        }

        if (username.trim().isEmpty()) {
            throw new ValidationException("Username cannot be empty.");
        }

        if (username.length() < 5) {
            throw new ValidationException("Username should contain at least 5 characters.");
        }
    }

    /**
     * Validates that a password meets the required criteria.
     *
     * <p>Requirements:
     * <ul>
     * <li>Password cannot be null</li>
     * <li>Password cannot be empty</li>
     * <li>Password must contain at least 8 characters</li>
     * <li>Password must contain at least one digit</li>
     * </ul>
     * </p>
     *
     * @param password the password to validate
     * @throws ValidationException if the password does not meet the requirements
     */
    public static void validatePassword(String password) throws ValidationException {
        if (password == null) {
            throw new ValidationException("Password cannot be null.");
        }

        if (password.trim().isEmpty()) {
            throw new ValidationException("Password cannot be empty.");
        }

        if (password.length() < 8) {
            throw new ValidationException("Password should contain at least 8 characters.");
        }

        boolean hasDigit = false;
        for (int index = 0; index < password.length(); index++) {
            if (Character.isDigit(password.charAt(index))) {
                hasDigit = true;
                break;
            }
        }

        if (!hasDigit) {
            throw new ValidationException("Password must contain at least one digit.");
        }
    }
}
