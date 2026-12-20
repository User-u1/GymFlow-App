package com.gymflow.repository;

import com.gymflow.model.Workout;
import com.gymflow.model.StrengthWorkout;
import com.gymflow.model.CardioWorkout;
import java.io.*;
import java.util.ArrayList;

/**
 * Handles the storage and retrieval of workout records.
 * Workout information is saved in a text file so it can be loaded again when
 * the application is restarted.
 */
public class WorkoutRepository {

    private ArrayList<Workout> workouts;
    private final String filePath = "data/workouts.txt";

    // Creates the workout list and loads any saved records.
    public WorkoutRepository() {
        workouts = new ArrayList<>();
        loadWorkouts();
    }

    // Returns all workouts currently stored in the application.
    public ArrayList<Workout> getAllWorkouts() {
        return workouts;
    }

    // Adds a workout to the list and saves the updated data.
    public void addWorkout(Workout workout) {
        workouts.add(workout);
        saveWorkouts();
    }

    // Finds a workout by its ID and replaces it with the updated version.
    public void updateWorkout(Workout updatedWorkout) {
        for (int i = 0; i < workouts.size(); i++) {
            if (workouts.get(i).getWorkoutId() == updatedWorkout.getWorkoutId()) {
                workouts.set(i, updatedWorkout);
                saveWorkouts();
                return;
            }
        }
    }

    // Removes a workout using its ID and saves the updated list.
    public void deleteWorkout(int workoutId) {
        for (int i = 0; i < workouts.size(); i++) {
            if (workouts.get(i).getWorkoutId() == workoutId) {
                workouts.remove(i);
                saveWorkouts();
                return;
            }
        }
    }

    /**
     * Writes all workouts to the text file.
     * The record type is saved first so the correct workout subclass can be
     * recreated when the data is loaded.
     */
    private void saveWorkouts() {

        File file = new File(filePath);
        File directory = file.getParentFile();

        if (!directory.exists()) {
            directory.mkdirs();
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {

            for (Workout workout : workouts) {

                if (workout instanceof StrengthWorkout) {

                    StrengthWorkout strength = (StrengthWorkout) workout;

                    writer.println("STRENGTH|" + strength.getWorkoutId() + "|"
                            + strength.getMemberId() + "|" + strength.getDate() + "|"
                            + strength.getDuration() + "|" + strength.getExerciseName()
                            + "|" + strength.getSets() + "|" + strength.getRepetitions()
                            + "|" + strength.getWeight());

                } else if (workout instanceof CardioWorkout) {

                    CardioWorkout cardio = (CardioWorkout) workout;

                    writer.println("CARDIO|" + cardio.getWorkoutId() + "|"
                            + cardio.getMemberId() + "|" + cardio.getDate() + "|"
                            + cardio.getDuration() + "|" + cardio.getActivityType()
                            + "|" + cardio.getDistance());
                }
            }

            if (writer.checkError()) {
                throw new IOException("Could not write workout data.");
            }

        } catch (IOException e) {
            throw new RuntimeException("Error saving workouts.", e);
        }
    }

    /**
     * Reads saved workouts from the text file.
     * Checks the record type to create either a StrengthWorkout or CardioWorkout
     * object. Invalid numeric records are skipped.
     */
    private void loadWorkouts() {

        File file = new File(filePath);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split("\\|", -1);

                try {

                    if (parts.length == 9 && parts[0].equals("STRENGTH")) {

                        workouts.add(new StrengthWorkout(
                                Integer.parseInt(parts[1]),
                                Integer.parseInt(parts[2]),
                                parts[3],
                                Integer.parseInt(parts[4]),
                                parts[5],
                                Integer.parseInt(parts[6]),
                                Integer.parseInt(parts[7]),
                                Double.parseDouble(parts[8])));

                    } else if (parts.length == 7 && parts[0].equals("CARDIO")) {

                        workouts.add(new CardioWorkout(
                                Integer.parseInt(parts[1]),
                                Integer.parseInt(parts[2]),
                                parts[3],
                                Integer.parseInt(parts[4]),
                                parts[5],
                                Double.parseDouble(parts[6])));
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Skipping invalid workout record: " + line);
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Error loading workouts.", e);
        }
    }
}
