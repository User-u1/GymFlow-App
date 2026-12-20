package com.gymflow.service;

import com.gymflow.model.Member;
import com.gymflow.model.Booking;
import com.gymflow.model.Workout;
import com.gymflow.repository.MemberRepository;
import com.gymflow.repository.BookingRepository;
import com.gymflow.repository.WorkoutRepository;
import com.gymflow.util.ValidationUtil;
import java.util.ArrayList;

public class MemberService {

    private MemberRepository memberRepository;
    private BookingRepository bookingRepository;
    private WorkoutRepository workoutRepository;

    public MemberService() {
        memberRepository = new MemberRepository();
        bookingRepository = new BookingRepository();
        workoutRepository = new WorkoutRepository();
    }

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

    public ArrayList<Member> getAllMembers() {
        return memberRepository.getAllMembers();
    }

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

    public void deleteMember(int memberId) {

        if (memberId <= 0) {
            throw new IllegalArgumentException("Member ID must be greater than zero");
        }

        if (memberRepository.findMemberById(memberId) == null) {
            throw new IllegalArgumentException("Member not found");
        }

        for (Booking booking : bookingRepository.getAllBookings()) {
            if (booking.getMemberId() == memberId) {
                throw new IllegalArgumentException("Cannot delete member because they have existing bookings");
            }
        }

        for (Workout workout : workoutRepository.getAllWorkouts()) {
            if (workout.getMemberId() == memberId) {
                throw new IllegalArgumentException("Cannot delete member because they have recorded workouts");
            }
        }

        memberRepository.deleteMember(memberId);
    }
}
