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

public class BookingService {

    private BookingRepository bookingRepository;
    private MemberRepository memberRepository;
    private FitnessClassRepository classRepository;

    public BookingService() {
        bookingRepository = new BookingRepository();
        memberRepository = new MemberRepository();
        classRepository = new FitnessClassRepository();
    }

    public ArrayList<Booking> getAllBookings() {
        return bookingRepository.getAllBookings();
    }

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
