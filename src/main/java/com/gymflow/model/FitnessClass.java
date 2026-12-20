package com.gymflow.model;

/**
 * Represents a fitness class available at the gym.
 * Stores the class details, assigned trainer and maximum capacity.
 */
public class FitnessClass {

    private int classId;
    private String className;
    private int trainerId;
    private String date;
    private String time;
    private int capacity;
    private String description;

    // Creates a fitness class with all its main details.
    public FitnessClass(int classId, String className, int trainerId,
            String date, String time, int capacity,
            String description) {

        this.classId = classId;
        this.className = className;
        this.trainerId = trainerId;
        this.date = date;
        this.time = time;
        this.capacity = capacity;
        this.description = description;
    }

    public int getClassId() {
        return classId;
    }

    public String getClassName() {
        return className;
    }

    public int getTrainerId() {
        return trainerId;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getDescription() {
        return description;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public void setTrainerId(int trainerId) {
        this.trainerId = trainerId;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Returns the class ID, name and date for display.
    @Override
    public String toString() {
        return classId + " - " + className + " (" + date + ")";
    }
}
