package com.gymflow.repository;

import com.gymflow.model.Booking;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class BookingRepository {

    private ArrayList<Booking> bookings;
    private final String filePath = "data/bookings.txt";

    public BookingRepository() {
        bookings = new ArrayList<>();
        loadBookings();
    }

    public ArrayList<Booking> getAllBookings() {
        return bookings;
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
        saveBookings();
    }

    public void updateBooking(Booking updatedBooking) {
        for (int i = 0; i < bookings.size(); i++) {
            if (bookings.get(i).getBookingId() == updatedBooking.getBookingId()) {
                bookings.set(i, updatedBooking);
                saveBookings();
                return;
            }
        }
    }

    public void deleteBooking(int bookingId) {
        bookings.removeIf(booking -> booking.getBookingId() == bookingId);
        saveBookings();
    }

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
        } catch (IOException e) {
            throw new RuntimeException("Error saving bookings.", e);
        }
    }

    private void loadBookings() {
        File file = new File(filePath);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");

                if (parts.length == 4) {
                    int bookingId = Integer.parseInt(parts[0]);
                    int memberId = Integer.parseInt(parts[1]);
                    int classId = Integer.parseInt(parts[2]);
                    String bookingDate = parts[3];

                    Booking booking = new Booking(
                            bookingId, memberId, classId, bookingDate);

                    bookings.add(booking);
                }
            }
        } catch (IOException | NumberFormatException e) {
            throw new RuntimeException("Error loading bookings.", e);
        }
    }
}
