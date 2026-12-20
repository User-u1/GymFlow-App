package com.gymflow.service;

import com.gymflow.model.Member;
import com.gymflow.model.Booking;
import com.gymflow.model.Workout;
import com.gymflow.repository.MemberRepository;
import com.gymflow.repository.BookingRepository;
import com.gymflow.repository.WorkoutRepository;
import com.gymflow.util.ValidationUtil;
import java.util.ArrayList;

/**
 * Handles the main operations for managing gym members.
 * Checks member information before allowing records to be added, updated or
 * deleted.
 */
public class MemberService {

    private MemberRepository memberRepository;
    private BookingRepository bookingRepository;
    private WorkoutRepository workoutRepository;

    // Creates the repositories needed to manage members, bookings and workouts.
    public MemberService() {
        memberRepository = new MemberRepository();
        bookingRepository = new BookingRepository();
        workoutRepository = new WorkoutRepository();
    }

    /**
     * Validates the member details before adding a new member.
     * Checks that the ID is unique and that the name and email have been entered
     * correctly.
     */
    public void addMember(Member member) {

        if (member == null) {
            throw new IllegalArgumentException("Member cannot be empty");
        }

        if (member.getMemberId() <= 0) {
            throw new IllegalArgumentException("Member ID must be greater than zero");
        }

        if (ValidationUtil.isEmpty(member.getName())) {
            throw new IllegalArgumentException("Member name cannot be empty");
        }

        if (!ValidationUtil.isValidEmail(member.getEmail())) {
            throw new IllegalArgumentException("Please enter a valid email");
        }

        if (memberRepository.findMemberById(member.getMemberId()) != null) {
            throw new IllegalArgumentException("Member ID already exists");
        }

        memberRepository.addMember(member);
    }

    // Returns all members currently stored in the repository.
    public ArrayList<Member> getAllMembers() {
        return memberRepository.getAllMembers();
    }

    /**
     * Validates the updated member details before saving them.
     * Checks that the member exists and that the required information is valid.
     */
    public void updateMember(Member member) {

        if (member == null) {
            throw new IllegalArgumentException("Member cannot be empty");
        }

        if (member.getMemberId() <= 0) {
            throw new IllegalArgumentException("Member ID must be greater than zero");
        }

        if (memberRepository.findMemberById(member.getMemberId()) == null) {
            throw new IllegalArgumentException("Member not found");
        }

        if (ValidationUtil.isEmpty(member.getName())) {
            throw new IllegalArgumentException("Member name cannot be empty");
        }

        if (!ValidationUtil.isValidEmail(member.getEmail())) {
            throw new IllegalArgumentException("Please enter a valid email");
        }

        memberRepository.updateMember(member);
    }

    /**
     * Checks whether a member can be deleted.
     * Members with existing bookings or recorded workouts cannot be removed.
     */
    public void deleteMember(int memberId) {

        if (memberId <= 0) {
            throw new IllegalArgumentException("Member ID must be greater than zero");
        }

        if (memberRepository.findMemberById(memberId) == null) {
            throw new IllegalArgumentException("Member not found");
        }

        // Checks whether the member has any existing bookings.
        for (Booking booking : bookingRepository.getAllBookings()) {
            if (booking.getMemberId() == memberId) {
                throw new IllegalArgumentException("Cannot delete member because they have existing bookings");
            }
        }

        // Checks whether the member has any recorded workouts.
        for (Workout workout : workoutRepository.getAllWorkouts()) {
            if (workout.getMemberId() == memberId) {
                throw new IllegalArgumentException("Cannot delete member because they have recorded workouts");
            }
        }

        memberRepository.deleteMember(memberId);
    }
}
