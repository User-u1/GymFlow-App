package com.gymflow.model;

/**
 * Represents a cardio workout.
 * Extends Workout by adding the activity type and distance covered.
 */
public class CardioWorkout extends Workout {

    private String activityType;
    private double distance;

    /**
     * Creates a cardio workout with its activity details and the common information
     * inherited from Workout.
     */
    public CardioWorkout(int workoutId, int memberId, String date, int duration,
            String activityType, double distance) {

        super(workoutId, memberId, date, duration);

        this.activityType = activityType;
        this.distance = distance;
    }

    public String getActivityType() {
        return activityType;
    }

    public double getDistance() {
        return distance;
    }

    // Returns the cardio workout details as a readable string.
    @Override
    public String getWorkoutDetails() {
        return activityType + " - " + distance + " km";
    }
}
