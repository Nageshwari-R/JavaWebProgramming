package model;

import exception.AuthenticationValidator;
import exception.ValidationException;
import service.UserOperations;

/**
 * Stores the basic details of a travel system user.
 *
 * <p>This Phase 2 class implements the UserOperations interface and provides
 * exception-based validation and authentication. It includes only the username
 * and password required by the reference document.</p>
 */

public class User implements UserOperations {
    private String username;
    private String password;

    /** Creates an empty user object. */
    public User() {
    }

    /**
     * Creates a user with a username and password.
     *
     * @param username the user's username
     * @param password the user's password
     */
     public User(String username, String password) {
        this.username = username;
        this.password = password;
     }

    /**
     * Returns the username.
     *
     * @return the username
     */
    @Override
    public String getUsername() {
        return username;
    }

    /**
     * Returns the password.
     *
     * @return the password
     */
    @Override
    public String getPassword() {
        return password;
    }

    /**
     * Changes the username.
     *
     * @param username the new username
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Changes the password.
     *
     * @param password the new password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /** Displays the stored user details for this console demonstration. */
    public void displayUser() {
        System.out.println("\nUser Details");
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
    }

    /**
     * Validates and registers a new user with the provided credentials.
     *
     * @param username the username to register
     * @param password the password to register
     * @throws ValidationException if the username or password is invalid
     */
    @Override
    public void register(String username, String password) throws ValidationException {
        AuthenticationValidator.validateUsername(username);
        AuthenticationValidator.validatePassword(password);
        this.username = username;
        this.password = password;
    }

    /**
     * Authenticates a user with the provided credentials.
     *
     * @param username the username to authenticate
     * @param password the password to authenticate
     * @return {@code true} if authentication is successful
     * @throws ValidationException if the credentials are invalid
     */
    @Override
    public boolean authenticate(String username, String password) throws ValidationException {
        AuthenticationValidator.validateUsername(username);
        AuthenticationValidator.validatePassword(password);
        return this.username.equals(username) && this.password.equals(password);
    }

    /**
     * Displays the current user details.
     */
    @Override
    public void displayUserDetails() {
        displayUser();
    }
    
}