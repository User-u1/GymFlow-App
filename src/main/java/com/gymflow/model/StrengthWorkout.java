package com.gymflow.model;

/**
 * Represents a strength training workout.
 * Extends Workout by adding exercise-specific information.
 */
public class StrengthWorkout extends Workout {

    private String exerciseName;
    private int sets;
    private int repetitions;
    private double weight;

    /**
     * Creates a strength workout with its exercise details and the common
     * information inherited from Workout.
     */
    public StrengthWorkout(int workoutId, int memberId, String date, int duration,
            String exerciseName, int sets, int repetitions, double weight) {

        super(workoutId, memberId, date, duration);

        this.exerciseName = exerciseName;
        this.sets = sets;
        this.repetitions = repetitions;
        this.weight = weight;
    }

    public String getExerciseName() {
        return exerciseName;
    }

    public int getSets() {
        return sets;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public double getWeight() {
        return weight;
    }

    // Returns the strength workout details as a readable string.
    @Override
    public String getWorkoutDetails() {
        return exerciseName + " - " + sets + " sets x " + repetitions
                + " reps at " + weight + " kg";
    }
}
