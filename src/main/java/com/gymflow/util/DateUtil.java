package com.gymflow.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class DateUtil {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MM-uuuu")
            .withResolverStyle(ResolverStyle.STRICT);

    public static LocalDate parseDate(String date) {
        try {
            return LocalDate.parse(date, DATE_FORMAT);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                    "Please enter a valid date in DD-MM-YYYY format.");
        }
    }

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

    public static String formatToday() {
        return LocalDate.now().format(DATE_FORMAT);
    }

    public static String formatDate(String date) {
        try {
            return parseStoredDate(date).format(DATE_FORMAT);
        } catch (IllegalArgumentException e) {
            return date;
        }
    }
}
