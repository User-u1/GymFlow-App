package com.gymflow.model;

/**
 * Represents a booking made by a member for a fitness class.
 * Stores the IDs of the member and class, along with the booking date.
 */
public class Booking {

    private int bookingId;
    private int memberId;
    private int classId;
    private String bookingDate;

    // Creates a booking using its ID, member ID, class ID and date.
    public Booking(int bookingId, int memberId, int classId, String bookingDate) {
        this.bookingId = bookingId;
        this.memberId = memberId;
        this.classId = classId;
        this.bookingDate = bookingDate;
    }

    public int getBookingId() {
        return bookingId;
    }

    public int getMemberId() {
        return memberId;
    }

    public int getClassId() {
        return classId;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public void setClassId(int classId) {
        this.classId = classId;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }

    // Returns a short summary of the booking for display.
    @Override
    public String toString() {
        return bookingId + " - Member " + memberId + " / Class " + classId;
    }
}
