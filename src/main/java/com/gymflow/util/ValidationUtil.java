package com.gymflow.util;

public class ValidationUtil {

    public static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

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
