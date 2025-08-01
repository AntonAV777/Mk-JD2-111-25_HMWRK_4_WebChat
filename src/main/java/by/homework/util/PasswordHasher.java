package by.homework.util;

import org.mindrot.jbcrypt.BCrypt;

public final class PasswordHasher {

    public static String hashPassword(String password) {
        validateNotEmpty(password);
        return BCrypt.hashpw(password, BCrypt.gensalt(12));
    }

    public static boolean checkPassword(String password, String hashedPassword) {
        return isNotEmpty(password)
                && isNotEmpty(hashedPassword)
                && BCrypt.checkpw(password, hashedPassword);
    }

    private static void validateNotEmpty(String value) {
        if (!isNotEmpty(value)) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }
    }

    private static boolean isNotEmpty(String value) {
        return value != null && !value.isEmpty();
    }
}