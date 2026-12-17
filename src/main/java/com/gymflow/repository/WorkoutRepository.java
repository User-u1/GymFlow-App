package com.gymflow.repository;

import com.gymflow.model.Workout;
import com.gymflow.model.StrengthWorkout;
import com.gymflow.model.CardioWorkout;
import java.io.*;
import java.util.ArrayList;

public class WorkoutRepository {

    private ArrayList<Workout> workouts;
    private final String filePath = "data/workouts.txt";

    public WorkoutRepository() {
        workouts = new ArrayList<>();
        loadWorkouts();
    }

    public ArrayList<Workout> getAllWorkouts() {
        return workouts;
    }

    public void addWorkout(Workout workout) {
        workouts.add(workout);
        saveWorkouts();
    }

    public void updateWorkout(Workout updatedWorkout) {
        for (int i = 0; i < workouts.size(); i++) {
            if (workouts.get(i).getWorkoutId() == updatedWorkout.getWorkoutId()) {
                workouts.set(i, updatedWorkout);
                saveWorkouts();
                return;
            }
        }
    }

    public void deleteWorkout(int workoutId) {
        for (int i = 0; i < workouts.size(); i++) {
            if (workouts.get(i).getWorkoutId() == workoutId) {
                workouts.remove(i);
                saveWorkouts();
                return;
            }
        }
    }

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
