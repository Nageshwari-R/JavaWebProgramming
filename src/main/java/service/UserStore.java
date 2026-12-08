package service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.servlet.ServletContext;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;

/** Stores registered travel users and verifies their credentials. */
public final class UserStore {
    private static final String EMAIL_PATTERN = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    private static final int HASH_ITERATIONS = 120_000;
    private static final int SALT_BYTES = 16;
    private static final int HASH_BITS = 256;
    private static final Pattern EMAIL_REGEX = Pattern.compile(EMAIL_PATTERN);

    private final ObjectMapper mapper = new ObjectMapper();
    private final Map<String, StoredAccount> accounts = new LinkedHashMap<>();
    private final Path storageFile;

    /** Loads saved users, or imports the demo users from the travel data file. */
    public UserStore(ServletContext context) throws IOException {
        String configuredPath = System.getProperty("travel.auth.data");
        storageFile = configuredPath == null || configuredPath.isBlank()
                ? Paths.get(System.getProperty("user.home"), ".travel-auth", "users.json")
                : Paths.get(configuredPath);

        if (Files.exists(storageFile)) {
            loadSavedAccounts();
        } else {
            importDemoAccounts(context);
            saveAccounts();
        }
    }

    /** Registers an account and persists it before returning. */
    public synchronized Account register(String name, String email, String password) throws IOException {
        String normalizedName = name == null ? "" : name.trim();
        String normalizedEmail = email == null ? "" : email.trim().toLowerCase();
        if (normalizedName.isEmpty() || !EMAIL_REGEX.matcher(normalizedEmail).matches()
                || password == null || password.length() < 6) {
            throw new IllegalArgumentException("Enter a name, valid email, and password of at least 6 characters.");
        }
        if (accounts.containsKey(normalizedEmail)) {
            throw new IllegalArgumentException("An account with this email already exists.");
        }

        StoredAccount stored = new StoredAccount(normalizedName, normalizedEmail, hashPassword(password));
        accounts.put(normalizedEmail, stored);
        try {
            saveAccounts();
        } catch (IOException exception) {
            accounts.remove(normalizedEmail);
            throw exception;
        }
        return new Account(stored.name, stored.email);
    }

    /** Returns the account when the supplied credentials are valid, or {@code null}. */
    public synchronized Account authenticate(String email, String password) {
        if (email == null || password == null) {
            return null;
        }
        StoredAccount stored = accounts.get(email.trim().toLowerCase());
        if (stored == null || !passwordMatches(password, stored.passwordHash)) {
            return null;
        }
        return new Account(stored.name, stored.email);
    }

    private void loadSavedAccounts() throws IOException {
        JsonNode users = mapper.readTree(storageFile.toFile()).path("users");
        if (!users.isArray()) {
            throw new IOException("The saved user file does not contain a users array.");
        }
        for (JsonNode user : users) {
            String name = user.path("name").asText("");
            String email = user.path("email").asText("").trim().toLowerCase();
            String passwordHash = user.path("passwordHash").asText("");
            if (!name.isBlank() && EMAIL_REGEX.matcher(email).matches() && passwordHash.startsWith("pbkdf2$")) {
                accounts.put(email, new StoredAccount(name, email, passwordHash));
            }
        }
    }

    private void importDemoAccounts(ServletContext context) throws IOException {
        try (InputStream input = context.getResourceAsStream("/WEB-INF/data.json")) {
            if (input == null) {
                return;
            }
            JsonNode users = mapper.readTree(input).path("users");
            if (!users.isArray()) {
                return;
            }
            for (JsonNode user : users) {
                String name = user.path("name").asText("").trim();
                String email = user.path("email").asText("").trim().toLowerCase();
                String password = user.path("password").asText("");
                if (!name.isEmpty() && EMAIL_REGEX.matcher(email).matches() && !password.isEmpty()) {
                    accounts.putIfAbsent(email, new StoredAccount(name, email, hashPassword(password)));
                }
            }
        }
    }

    private void saveAccounts() throws IOException {
        Path parent = storageFile.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        ObjectNode root = mapper.createObjectNode();
        ArrayNode users = root.putArray("users");
        for (StoredAccount account : accounts.values()) {
            ObjectNode user = users.addObject();
            user.put("name", account.name);
            user.put("email", account.email);
            user.put("passwordHash", account.passwordHash);
        }
        mapper.writerWithDefaultPrettyPrinter().writeValue(storageFile.toFile(), root);
    }

    private static String hashPassword(String password) throws IOException {
        byte[] salt = new byte[SALT_BYTES];
        new SecureRandom().nextBytes(salt);
        byte[] hash = deriveHash(password, salt, HASH_ITERATIONS);
        return "pbkdf2$" + HASH_ITERATIONS + "$" + Base64.getEncoder().encodeToString(salt)
                + "$" + Base64.getEncoder().encodeToString(hash);
    }

    private static boolean passwordMatches(String password, String encodedHash) {
        try {
            String[] parts = encodedHash.split("\\$");
            if (parts.length != 4 || !"pbkdf2".equals(parts[0])) {
                return false;
            }
            int iterations = Integer.parseInt(parts[1]);
            byte[] salt = Base64.getDecoder().decode(parts[2]);
            byte[] expected = Base64.getDecoder().decode(parts[3]);
            byte[] actual = deriveHash(password, salt, iterations);
            return MessageDigest.isEqual(expected, actual);
        } catch (IllegalArgumentException | IOException exception) {
            return false;
        }
    }

    private static byte[] deriveHash(String password, byte[] salt, int iterations) throws IOException {
        PBEKeySpec keySpec = new PBEKeySpec(password.toCharArray(), salt, iterations, HASH_BITS);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(keySpec).getEncoded();
        } catch (GeneralSecurityException exception) {
            throw new IOException("Unable to hash the password.", exception);
        } finally {
            keySpec.clearPassword();
        }
    }

    /** Represents the non-sensitive profile fields stored in an authenticated session. */
    public static final class Account {
        private final String name;
        private final String email;

        private Account(String name, String email) {
            this.name = name;
            this.email = email;
        }

        /** Returns the account holder's name. */
        public String getName() {
            return name;
        }

        /** Returns the account email address. */
        public String getEmail() {
            return email;
        }
    }

    private static final class StoredAccount {
        private final String name;
        private final String email;
        private final String passwordHash;

        private StoredAccount(String name, String email, String passwordHash) {
            this.name = name;
            this.email = email;
            this.passwordHash = passwordHash;
        }
    }
}