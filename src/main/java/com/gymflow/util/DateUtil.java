package com.gymflow.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/**
 * Provides utility methods for handling dates in GymFlow.
 * Uses the DD-MM-YYYY format to keep dates consistent throughout the
 * application.
 */
public class DateUtil {

    // Defines the date format and checks that dates are valid.
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MM-uuuu")
            .withResolverStyle(ResolverStyle.STRICT);

    /**
     * Converts a date entered by the user into a LocalDate.
     * Only accepts dates in DD-MM-YYYY format.
     */
    public static LocalDate parseDate(String date) {
        try {
            return LocalDate.parse(date, DATE_FORMAT);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                    "Please enter a valid date in DD-MM-YYYY format.");
        }
    }

    /**
     * Reads a stored date from the data files.
     * Supports both DD-MM-YYYY and the older ISO date format.
     */
    public static LocalDate parseStoredDate(String date) {
        try {
            return parseDate(date);
        } catch (IllegalArgumentException e) {
            try {
                return LocalDate.parse(date);
            } catch (DateTimeParseException ex) {
                throw new IllegalArgumentException("Invalid stored date: " + date);
            }
        }
    }

    // Returns today's date using the application's date format.
    public static String formatToday() {
        return LocalDate.now().format(DATE_FORMAT);
    }

    /**
     * Converts a stored date into DD-MM-YYYY format.
     * If the value cannot be parsed, the original value is returned.
     */
    public static String formatDate(String date) {
        try {
            return parseStoredDate(date).format(DATE_FORMAT);
        } catch (IllegalArgumentException e) {
            return date;
        }
    }
}
