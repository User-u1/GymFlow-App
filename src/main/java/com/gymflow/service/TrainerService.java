package com.gymflow.service;

import com.gymflow.model.Trainer;
import com.gymflow.repository.TrainerRepository;
import java.util.ArrayList;

public class TrainerService {

    private TrainerRepository trainerRepository;

    public TrainerService() {
        trainerRepository = new TrainerRepository();
    }

    public void addTrainer(Trainer trainer) {

        if (trainer.getName() == null || trainer.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Trainer name cannot be empty");
        }

        if (trainer.getEmail() == null || !trainer.getEmail().contains("@")) {
            throw new IllegalArgumentException("Please enter a valid email");
        }

        if (trainerRepository.findTrainerById(trainer.getTrainerId()) != null) {
            throw new IllegalArgumentException("Trainer ID already exists");
        }

        trainerRepository.addTrainer(trainer);
    }

    public ArrayList<Trainer> getAllTrainers() {
        return trainerRepository.getAllTrainers();
    }

    public void updateTrainer(Trainer trainer) {

        if (trainerRepository.findTrainerById(trainer.getTrainerId()) == null) {
            throw new IllegalArgumentException("Trainer not found");
        }

        if (trainer.getName() == null || trainer.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Trainer name cannot be empty");
        }

        if (trainer.getEmail() == null || !trainer.getEmail().contains("@")) {
            throw new IllegalArgumentException("Please enter a valid email");
        }

        trainerRepository.updateTrainer(trainer);
    }

    public void deleteTrainer(int trainerId) {

        if (trainerRepository.findTrainerById(trainerId) == null) {
            throw new IllegalArgumentException("Trainer not found");
        }

        trainerRepository.deleteTrainer(trainerId);
    }
}
