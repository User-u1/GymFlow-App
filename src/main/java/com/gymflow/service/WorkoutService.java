package com.gymflow.service;

import com.gymflow.model.Workout;
import com.gymflow.model.StrengthWorkout;
import com.gymflow.model.CardioWorkout;
import com.gymflow.repository.WorkoutRepository;
import com.gymflow.repository.MemberRepository;

public class WorkoutService {

    private WorkoutRepository workoutRepository;
    private MemberRepository memberRepository;

    public WorkoutService() {
        workoutRepository = new WorkoutRepository();
        memberRepository = new MemberRepository();
    }

    public java.util.ArrayList<Workout> getAllWorkouts() {
        return workoutRepository.getAllWorkouts();
    }

    public void addWorkout(Workout workout) throws Exception {

        if (workout.getWorkoutId() <= 0) {
            throw new Exception("Workout ID must be greater than zero.");
        }

        if (workout.getMemberId() <= 0 ||
                !memberExists(workout.getMemberId())) {
            throw new Exception("Please select a valid member.");
        }

        if (workout.getDate() == null || workout.getDate().trim().isEmpty()) {
            throw new Exception("Please enter a workout date.");
        }

        if (workout.getDuration() <= 0) {
            throw new Exception("Workout duration must be greater than zero.");
        }

        for (Workout existing : workoutRepository.getAllWorkouts()) {
            if (existing.getWorkoutId() == workout.getWorkoutId()) {
                throw new Exception("Workout ID already exists.");
            }
        }

        if (workout instanceof StrengthWorkout) {
            StrengthWorkout strength = (StrengthWorkout) workout;

            if (strength.getExerciseName().trim().isEmpty()
                    || strength.getSets() <= 0
                    || strength.getRepetitions() <= 0
                    || strength.getWeight() < 0) {
                throw new Exception("Please enter valid strength workout details.");
            }
        }

        if (workout instanceof CardioWorkout) {
            CardioWorkout cardio = (CardioWorkout) workout;

            if (cardio.getActivityType().trim().isEmpty()
                    || cardio.getDistance() < 0) {
                throw new Exception("Please enter valid cardio workout details.");
            }
        }

        workoutRepository.addWorkout(workout);
    }

    public void updateWorkout(Workout workout) throws Exception {

        boolean found = false;

        for (Workout existing : workoutRepository.getAllWorkouts()) {
            if (existing.getWorkoutId() == workout.getWorkoutId()) {
                found = true;
                break;
            }
        }

        if (!found) {
            throw new Exception("Workout not found.");
        }

        if (!memberExists(workout.getMemberId())) {
            throw new Exception("Please select a valid member.");
        }

        if (workout.getDate() == null || workout.getDate().trim().isEmpty()) {
            throw new Exception("Please enter a workout date.");
        }

        if (workout.getDuration() <= 0) {
            throw new Exception("Workout duration must be greater than zero.");
        }

        workoutRepository.updateWorkout(workout);
    }

    public void deleteWorkout(int workoutId) throws Exception {

        boolean found = false;

        for (Workout workout : workoutRepository.getAllWorkouts()) {
            if (workout.getWorkoutId() == workoutId) {
                found = true;
                break;
            }
        }

        if (!found) {
            throw new Exception("Workout not found.");
        }

        workoutRepository.deleteWorkout(workoutId);
    }

    private boolean memberExists(int memberId) {
        for (com.gymflow.model.Member member : memberRepository.getAllMembers()) {
            if (member.getMemberId() == memberId) {
                return true;
            }
        }

        return false;
    }
}
