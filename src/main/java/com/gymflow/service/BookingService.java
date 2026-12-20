package com.gymflow.service;

import com.gymflow.model.Booking;
import com.gymflow.model.Member;
import com.gymflow.model.FitnessClass;
import com.gymflow.repository.BookingRepository;
import com.gymflow.repository.MemberRepository;
import com.gymflow.repository.FitnessClassRepository;
import com.gymflow.util.ValidationUtil;
import com.gymflow.util.DateUtil;
import java.util.ArrayList;

/**
 * Handles the main booking operations and checks that bookings follow the gym's
 * rules before they are saved.
 */
public class BookingService {

    private BookingRepository bookingRepository;
    private MemberRepository memberRepository;
    private FitnessClassRepository classRepository;

    /**
     * Creates the repositories needed to manage bookings, members and fitness
     * classes.
     */
    public BookingService() {
        bookingRepository = new BookingRepository();
        memberRepository = new MemberRepository();
        classRepository = new FitnessClassRepository();
    }

    // Returns all bookings stored in the booking repository.
    public ArrayList<Booking> getAllBookings() {
        return bookingRepository.getAllBookings();
    }

    /**
     * Checks the booking details before adding a new booking.
     * This includes checking the ID, date, member, class, duplicate bookings and
     * available class capacity.
     */
    public void addBooking(Booking booking) {

        if (booking == null) {
            throw new IllegalArgumentException("Booking cannot be empty.");
        }

        if (booking.getBookingId() <= 0) {
            throw new IllegalArgumentException("Booking ID must be greater than zero.");
        }

        if (ValidationUtil.isEmpty(booking.getBookingDate())) {
            throw new IllegalArgumentException("Booking date is required.");
        }

        DateUtil.parseDate(booking.getBookingDate());

        for (Booking existingBooking : bookingRepository.getAllBookings()) {

            if (existingBooking.getBookingId() == booking.getBookingId()) {
                throw new IllegalArgumentException("Booking ID already exists.");
            }

            if (existingBooking.getMemberId() == booking.getMemberId()
                    && existingBooking.getClassId() == booking.getClassId()) {
                throw new IllegalArgumentException("This member is already booked onto this class.");
            }
        }

        // Checks that the member selected for the booking exists.
        boolean memberExists = false;

        for (Member member : memberRepository.getAllMembers()) {
            if (member.getMemberId() == booking.getMemberId()) {
                memberExists = true;
                break;
            }
        }

        if (!memberExists) {
            throw new IllegalArgumentException("Selected member does not exist.");
        }

        // Finds the selected fitness class and checks that it exists.
        FitnessClass selectedClass = null;

        for (FitnessClass fitnessClass : classRepository.getAllClasses()) {
            if (fitnessClass.getClassId() == booking.getClassId()) {
                selectedClass = fitnessClass;
                break;
            }
        }

        if (selectedClass == null) {
            throw new IllegalArgumentException("Selected class does not exist.");
        }

        // Counts existing bookings to make sure the class is not full.
        int bookingCount = 0;

        for (Booking existingBooking : bookingRepository.getAllBookings()) {
            if (existingBooking.getClassId() == booking.getClassId()) {
                bookingCount++;
            }
        }

        if (bookingCount >= selectedClass.getCapacity()) {
            throw new IllegalArgumentException("This fitness class is full.");
        }

        bookingRepository.addBooking(booking);
    }

    // Checks that a booking exists before removing it.
    public void deleteBooking(int bookingId) {

        boolean bookingExists = false;

        for (Booking booking : bookingRepository.getAllBookings()) {
            if (booking.getBookingId() == bookingId) {
                bookingExists = true;
                break;
            }
        }

        if (!bookingExists) {
            throw new IllegalArgumentException("Booking not found.");
        }

        bookingRepository.deleteBooking(bookingId);
    }
}
