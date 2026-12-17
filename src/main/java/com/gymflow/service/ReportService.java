package com.gymflow.service;

import com.gymflow.repository.MemberRepository;
import com.gymflow.repository.TrainerRepository;
import com.gymflow.repository.FitnessClassRepository;
import com.gymflow.repository.BookingRepository;
import com.gymflow.repository.WorkoutRepository;
import com.gymflow.model.Workout;
import com.gymflow.model.StrengthWorkout;
import com.gymflow.model.CardioWorkout;

public class ReportService {

    private MemberRepository memberRepository;
    private TrainerRepository trainerRepository;
    private FitnessClassRepository fitnessClassRepository;
    private BookingRepository bookingRepository;
    private WorkoutRepository workoutRepository;

    public ReportService() {
        memberRepository = new MemberRepository();
        trainerRepository = new TrainerRepository();
        fitnessClassRepository = new FitnessClassRepository();
        bookingRepository = new BookingRepository();
        workoutRepository = new WorkoutRepository();
    }

    public int getTotalMembers() {
        return memberRepository.getAllMembers().size();
    }

    public int getTotalTrainers() {
        return trainerRepository.getAllTrainers().size();
    }

    public int getTotalClasses() {
        return fitnessClassRepository.getAllClasses().size();
    }

    public int getTotalBookings() {
        return bookingRepository.getAllBookings().size();
    }

    public int getTotalWorkouts() {
        return workoutRepository.getAllWorkouts().size();
    }

    public int getTotalStrengthWorkouts() {
        int total = 0;

        for (Workout workout : workoutRepository.getAllWorkouts()) {
            if (workout instanceof StrengthWorkout) {
                total++;
            }
        }

        return total;
    }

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
