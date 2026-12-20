package com.gymflow.service;

import com.gymflow.repository.MemberRepository;
import com.gymflow.repository.TrainerRepository;
import com.gymflow.repository.FitnessClassRepository;
import com.gymflow.repository.BookingRepository;
import com.gymflow.repository.WorkoutRepository;
import com.gymflow.model.Workout;
import com.gymflow.model.StrengthWorkout;
import com.gymflow.model.CardioWorkout;

/**
 * Provides information used to generate reports about the gym, including
 * members, trainers, classes, bookings and different types of workouts.
 */
public class ReportService {

    private MemberRepository memberRepository;
    private TrainerRepository trainerRepository;
    private FitnessClassRepository fitnessClassRepository;
    private BookingRepository bookingRepository;
    private WorkoutRepository workoutRepository;

    // Creates the repositories needed to collect report information.
    public ReportService() {
        memberRepository = new MemberRepository();
        trainerRepository = new TrainerRepository();
        fitnessClassRepository = new FitnessClassRepository();
        bookingRepository = new BookingRepository();
        workoutRepository = new WorkoutRepository();
    }

    // Returns the total number of registered members.
    public int getTotalMembers() {
        return memberRepository.getAllMembers().size();
    }

    // Returns the total number of trainers.
    public int getTotalTrainers() {
        return trainerRepository.getAllTrainers().size();
    }

    // Returns the total number of fitness classes.
    public int getTotalClasses() {
        return fitnessClassRepository.getAllClasses().size();
    }

    // Returns the total number of bookings.
    public int getTotalBookings() {
        return bookingRepository.getAllBookings().size();
    }

    // Returns the total number of recorded workouts.
    public int getTotalWorkouts() {
        return workoutRepository.getAllWorkouts().size();
    }

    /**
     * Counts how many recorded workouts are strength workouts.
     * Uses instanceof to identify the type of each workout.
     */
    public int getTotalStrengthWorkouts() {
        int total = 0;

        for (Workout workout : workoutRepository.getAllWorkouts()) {
            if (workout instanceof StrengthWorkout) {
                total++;
            }
        }

        return total;
    }

    /**
     * Counts how many recorded workouts are cardio workouts.
     * Uses instanceof to identify the type of each workout.
     */
    public int getTotalCardioWorkouts() {
        int total = 0;

        for (Workout workout : workoutRepository.getAllWorkouts()) {
            if (workout instanceof CardioWorkout) {
                total++;
            }
        }

        return total;
    }
}
