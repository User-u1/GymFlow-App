package com.gymflow.service;

import com.gymflow.model.Workout;
import com.gymflow.model.StrengthWorkout;
import com.gymflow.model.CardioWorkout;
import com.gymflow.model.Member;
import com.gymflow.repository.WorkoutRepository;
import com.gymflow.repository.MemberRepository;
import com.gymflow.util.ValidationUtil;
import com.gymflow.util.DateUtil;
import java.util.ArrayList;

/**
 * Handles the main operations for managing workouts.
 * Checks workout information before allowing records to be added, updated or
 * deleted.
 */
public class WorkoutService {

    private WorkoutRepository workoutRepository;
    private MemberRepository memberRepository;

    /**
     * Creates the repositories needed to manage workouts and check the members
     * assigned to them.
     */
    public WorkoutService() {
        workoutRepository = new WorkoutRepository();
        memberRepository = new MemberRepository();
    }

    // Returns all workouts currently stored in the repository.
    public ArrayList<Workout> getAllWorkouts() {
        return workoutRepository.getAllWorkouts();
    }

    /**
     * Validates the workout details and checks that its ID is unique before adding
     * it to the repository.
     */
    public void addWorkout(Workout workout) throws Exception {

        validateWorkout(workout);

        for (Workout existing : workoutRepository.getAllWorkouts()) {
            if (existing.getWorkoutId() == workout.getWorkoutId()) {
                throw new IllegalArgumentException("Workout ID already exists.");
            }
        }

        workoutRepository.addWorkout(workout);
    }

    /**
     * Checks the updated workout details and confirms that the workout already
     * exists before saving the changes.
     */
    public void updateWorkout(Workout workout) throws Exception {

        validateWorkout(workout);

        boolean found = false;

        for (Workout existing : workoutRepository.getAllWorkouts()) {
            if (existing.getWorkoutId() == workout.getWorkoutId()) {
                found = true;
                break;
            }
        }

        if (!found) {
            throw new IllegalArgumentException("Workout not found.");
        }

        workoutRepository.updateWorkout(workout);
    }

    // Checks that a workout exists before removing it.
    public void deleteWorkout(int workoutId) throws Exception {

        boolean found = false;

        for (Workout workout : workoutRepository.getAllWorkouts()) {
            if (workout.getWorkoutId() == workoutId) {
                found = true;
                break;
            }
        }

        if (!found) {
            throw new IllegalArgumentException("Workout not found.");
        }

        workoutRepository.deleteWorkout(workoutId);
    }

    /**
     * Checks the common workout details and then validates the fields specific to
     * the workout's type.
     */
    private void validateWorkout(Workout workout) {

        if (workout == null) {
            throw new IllegalArgumentException("Workout cannot be empty.");
        }

        if (workout.getWorkoutId() <= 0) {
            throw new IllegalArgumentException("Workout ID must be greater than zero.");
        }

        if (!memberExists(workout.getMemberId())) {
            throw new IllegalArgumentException("Please select a valid member.");
        }

        if (ValidationUtil.isEmpty(workout.getDate())) {
            throw new IllegalArgumentException("Please enter a workout date.");
        }

        DateUtil.parseDate(workout.getDate());

        if (workout.getDuration() <= 0) {
            throw new IllegalArgumentException("Workout duration must be greater than zero.");
        }

        // Checks the additional details for a strength workout.
        if (workout instanceof StrengthWorkout) {

            StrengthWorkout strength = (StrengthWorkout) workout;

            if (ValidationUtil.isEmpty(strength.getExerciseName())
                    || strength.getSets() <= 0
                    || strength.getRepetitions() <= 0
                    || strength.getWeight() < 0) {
                throw new IllegalArgumentException("Please enter valid strength workout details.");
            }

        // Checks the additional details for a cardio workout.
        } else if (workout instanceof CardioWorkout) {

            CardioWorkout cardio = (CardioWorkout) workout;

            if (ValidationUtil.isEmpty(cardio.getActivityType())
                    || cardio.getDistance() < 0) {
                throw new IllegalArgumentException("Please enter valid cardio workout details.");
            }

        } else {
            throw new IllegalArgumentException("Invalid workout type.");
        }
    }

    // Checks whether a member with the given ID exists.
    private boolean memberExists(int memberId) {

        for (Member member : memberRepository.getAllMembers()) {
            if (member.getMemberId() == memberId) {
                return true;
            }
        }

        return false;
    }
}
