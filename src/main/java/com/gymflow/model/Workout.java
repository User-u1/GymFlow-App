package com.gymflow.model;

/**
 * Abstract parent class representing a workout in GymFlow.
 * Contains the common information shared by different workout types.
 */
public abstract class Workout {

    private int workoutId;
    private int memberId;
    private String date;
    private int duration;

    // Creates a workout with its ID, member ID, date and duration.
    public Workout(int workoutId, int memberId, String date, int duration) {
        this.workoutId = workoutId;
        this.memberId = memberId;
        this.date = date;
        this.duration = duration;
    }

    public int getWorkoutId() {
        return workoutId;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getDate() {
        return date;
    }

    public int getDuration() {
        return duration;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    /**
     * Returns details specific to the type of workout.
     * Subclasses must provide their own implementation.
     */
    public abstract String getWorkoutDetails();
}
