package com.gymflow.model;

public class CardioWorkout extends Workout {

    private String activityType;
    private double distance;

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

    @Override
    public String getWorkoutDetails() {
        return activityType + " - " + distance + " km";
    }
}
