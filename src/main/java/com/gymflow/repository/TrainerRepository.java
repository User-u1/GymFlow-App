package com.gymflow.repository;

import com.gymflow.model.Trainer;
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TrainerRepository {

    private ArrayList<Trainer> trainers = new ArrayList<>();

    private final String filePath = "data/trainers.txt";

    public TrainerRepository() {
        loadTrainers();
    }

    public void addTrainer(Trainer trainer) {
        trainers.add(trainer);
        saveTrainers();
    }

    public ArrayList<Trainer> getAllTrainers() {
        return trainers;
    }

    public Trainer findTrainerById(int trainerId) {

        for (Trainer trainer : trainers) {
            if (trainer.getTrainerId() == trainerId) {
                return trainer;
            }
        }

        return null;
    }

    public void updateTrainer(Trainer updatedTrainer) {

        for (int i = 0; i < trainers.size(); i++) {

            if (trainers.get(i).getTrainerId() == updatedTrainer.getTrainerId()) {
                trainers.set(i, updatedTrainer);
                saveTrainers();
                return;
            }
        }
    }

    public void deleteTrainer(int trainerId) {

        for (int i = 0; i < trainers.size(); i++) {

            if (trainers.get(i).getTrainerId() == trainerId) {
                trainers.remove(i);
                saveTrainers();
                return;
            }
        }
    }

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
