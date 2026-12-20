package com.gymflow.repository;

import com.gymflow.model.Trainer;
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Handles the storage and retrieval of trainer records.
 * Trainer information is saved in a text file so it can be loaded again when
 * the application is restarted.
 */
public class TrainerRepository {

    private ArrayList<Trainer> trainers = new ArrayList<>();

    private final String filePath = "data/trainers.txt";

    // Loads the saved trainers when the repository is created.
    public TrainerRepository() {
        loadTrainers();
    }

    // Adds a new trainer to the list and saves the updated data.
    public void addTrainer(Trainer trainer) {
        trainers.add(trainer);
        saveTrainers();
    }

    // Returns all trainers currently stored in the application.
    public ArrayList<Trainer> getAllTrainers() {
        return trainers;
    }

    /**
     * Searches for a trainer using their ID.
     * Returns null if no matching trainer is found.
     */
    public Trainer findTrainerById(int trainerId) {

        for (Trainer trainer : trainers) {
            if (trainer.getTrainerId() == trainerId) {
                return trainer;
            }
        }

        return null;
    }

    /**
     * Finds a trainer by their ID, replaces their details and saves the updated
     * information.
     */
    public void updateTrainer(Trainer updatedTrainer) {

        for (int i = 0; i < trainers.size(); i++) {

            if (trainers.get(i).getTrainerId() == updatedTrainer.getTrainerId()) {
                trainers.set(i, updatedTrainer);
                saveTrainers();
                return;
            }
        }
    }

    // Removes a trainer using their ID and saves the updated list.
    public void deleteTrainer(int trainerId) {

        for (int i = 0; i < trainers.size(); i++) {

            if (trainers.get(i).getTrainerId() == trainerId) {
                trainers.remove(i);
                saveTrainers();
                return;
            }
        }
    }

    /**
     * Writes all trainers to the text file.
     * Each trainer is stored on a separate line, with their details separated by
     * the | character.
     */
    private void saveTrainers() {

        File file = new File(filePath);
        File directory = file.getParentFile();

        if (!directory.exists()) {
            directory.mkdirs();
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {

            for (Trainer trainer : trainers) {

                writer.println(
                        trainer.getTrainerId() + "|" +
                                trainer.getName() + "|" +
                                trainer.getEmail() + "|" +
                                trainer.getPhone() + "|" +
                                trainer.getSpecialisation() + "|" +
                                trainer.getHireDate());
            }

            if (writer.checkError()) {
                throw new IOException("Could not write trainer data.");
            }

        } catch (IOException e) {
            throw new RuntimeException("Could not save trainers.", e);
        }
    }

    /**
     * Reads saved trainers from the text file and adds them to the application
     * list. Invalid records are skipped.
     */
    private void loadTrainers() {

        File file = new File(filePath);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] details = line.split("\\|", -1);

                if (details.length == 6) {

                    try {

                        int id = Integer.parseInt(details[0]);

                        Trainer trainer = new Trainer(
                                id,
                                details[1],
                                details[2],
                                details[3],
                                details[4],
                                details[5]);

                        trainers.add(trainer);

                    } catch (NumberFormatException e) {
                        System.out.println("Skipping invalid trainer record: " + line);
                    }
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Could not load trainers.", e);
        }
    }
}
