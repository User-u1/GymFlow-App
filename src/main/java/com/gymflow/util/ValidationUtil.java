package com.gymflow.util;

/**
 * Provides reusable validation methods for checking user input throughout the
 * GymFlow application.
 */
public class ValidationUtil {

    /**
     * Checks whether a string is null, empty or contains
     * only whitespace characters.
     *
     * @param value the string to check
     * @return true if the value is empty, otherwise false
     */
    public static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    /**
     * Performs a basic check to see whether an email address
     * has a valid structure.
     *
     * @param email the email address to check
     * @return true if the email passes the checks, otherwise false
     */
    public static boolean isValidEmail(String email) {
        if (isEmpty(email) || email.contains(" ")) {
            return false;
        }

        int atPosition = email.indexOf("@");
        int dotPosition = email.lastIndexOf(".");

        return atPosition > 0
                && dotPosition > atPosition + 1
                && dotPosition < email.length() - 1;
    }
}
