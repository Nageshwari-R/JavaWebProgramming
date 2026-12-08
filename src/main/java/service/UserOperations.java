package service;

import exception.ValidationException;

/**
 * Interface defining user operations for the Travel Management System.
 *
 * <p>This interface provides contracts for user authentication, registration,
 * and validation operations that must be implemented by user-related classes.</p>
 */
public interface UserOperations {

    /**
     * Validates and registers a new user with the provided credentials.
     *
     * @param username the username to register
     * @param password the password to register
     * @throws ValidationException if the username or password is invalid
     */
    void register(String username, String password) throws ValidationException;

    /**
     * Authenticates a user with the provided credentials.
     *
     * @param username the username to authenticate
     * @param password the password to authenticate
     * @return {@code true} if authentication is successful
     * @throws ValidationException if the credentials are invalid
     */
    boolean authenticate(String username, String password) throws ValidationException;

    /**
     * Displays the current user details.
     */
    void displayUserDetails();

    /**
     * Returns the current username.
     *
     * @return the username
     */
    String getUsername();

    /**
     * Returns the current password.
     *
     * @return the password
     */
    String getPassword();
}
