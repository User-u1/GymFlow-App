package com.gymflow.repository;

import com.gymflow.model.Booking;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

/**
 * Handles the storage and retrieval of booking records.
 * Booking information is saved in a text file so it can be loaded again when
 * the application is restarted.
 */
public class BookingRepository {

    private ArrayList<Booking> bookings;
    private final String filePath = "data/bookings.txt";

    // Creates the booking list and loads any saved records.
    public BookingRepository() {
        bookings = new ArrayList<>();
        loadBookings();
    }

    // Returns all bookings currently stored in the application.
    public ArrayList<Booking> getAllBookings() {
        return bookings;
    }

    // Adds a booking to the list and saves the updated data.
    public void addBooking(Booking booking) {
        bookings.add(booking);
        saveBookings();
    }

    // Removes a booking using its ID and saves the updated list.
    public void deleteBooking(int bookingId) {
        for (int i = 0; i < bookings.size(); i++) {
            if (bookings.get(i).getBookingId() == bookingId) {
                bookings.remove(i);
                saveBookings();
                return;
            }
        }
    }

    /**
     * Writes all bookings to the text file.
     * Each booking is stored on a separate line, with its fields separated by the |
     * character.
     */
    private void saveBookings() {

        File file = new File(filePath);
        File directory = file.getParentFile();

        if (!directory.exists()) {
            directory.mkdirs();
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {

            for (Booking booking : bookings) {
                writer.println(
                        booking.getBookingId() + "|" +
                                booking.getMemberId() + "|" +
                                booking.getClassId() + "|" +
                                booking.getBookingDate());
            }

            if (writer.checkError()) {
                throw new IOException("Could not write booking data.");
            }

        } catch (IOException e) {
            throw new RuntimeException("Error saving bookings.", e);
        }
    }

    /**
     * Reads saved bookings from the text file and adds them
     * to the application list. Invalid records are skipped.
     */
    private void loadBookings() {

        File file = new File(filePath);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split("\\|", -1);

                if (parts.length == 4) {

                    try {
                        int bookingId = Integer.parseInt(parts[0]);
                        int memberId = Integer.parseInt(parts[1]);
                        int classId = Integer.parseInt(parts[2]);
                        String bookingDate = parts[3];

                        Booking booking = new Booking(
                                bookingId, memberId, classId, bookingDate);

                        bookings.add(booking);

                    } catch (NumberFormatException e) {
                        System.out.println("Skipping invalid booking record: " + line);
                    }
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Error loading bookings.", e);
        }
    }
}
