package com.gymflow.model;

public abstract class Workout {

    private int workoutId;
    private int memberId;
    private String date;
    private int duration;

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

    public abstract String getWorkoutDetails();
}
