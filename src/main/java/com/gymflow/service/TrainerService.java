package com.gymflow.service;

import com.gymflow.model.Trainer;
import com.gymflow.model.FitnessClass;
import com.gymflow.repository.TrainerRepository;
import com.gymflow.repository.FitnessClassRepository;
import com.gymflow.util.ValidationUtil;
import java.util.ArrayList;

public class TrainerService {

    private TrainerRepository trainerRepository;
    private FitnessClassRepository fitnessClassRepository;

    public TrainerService() {
        trainerRepository = new TrainerRepository();
        fitnessClassRepository = new FitnessClassRepository();
    }

    public void addTrainer(Trainer trainer) {

        if (trainer == null) {
            throw new IllegalArgumentException("Trainer cannot be empty");
        }

        if (trainer.getTrainerId() <= 0) {
            throw new IllegalArgumentException("Trainer ID must be greater than zero");
        }

        if (ValidationUtil.isEmpty(trainer.getName())) {
            throw new IllegalArgumentException("Trainer name cannot be empty");
        }

        if (!ValidationUtil.isValidEmail(trainer.getEmail())) {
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

        if (trainer == null) {
            throw new IllegalArgumentException("Trainer cannot be empty");
        }

        if (trainer.getTrainerId() <= 0) {
            throw new IllegalArgumentException("Trainer ID must be greater than zero");
        }

        if (trainerRepository.findTrainerById(trainer.getTrainerId()) == null) {
            throw new IllegalArgumentException("Trainer not found");
        }

        if (ValidationUtil.isEmpty(trainer.getName())) {
            throw new IllegalArgumentException("Trainer name cannot be empty");
        }

        if (!ValidationUtil.isValidEmail(trainer.getEmail())) {
            throw new IllegalArgumentException("Please enter a valid email");
        }

        trainerRepository.updateTrainer(trainer);
    }

    public void deleteTrainer(int trainerId) {

        if (trainerId <= 0) {
            throw new IllegalArgumentException("Trainer ID must be greater than zero");
        }

        if (trainerRepository.findTrainerById(trainerId) == null) {
            throw new IllegalArgumentException("Trainer not found");
        }

        for (FitnessClass fitnessClass : fitnessClassRepository.getAllClasses()) {
            if (fitnessClass.getTrainerId() == trainerId) {
                throw new IllegalArgumentException(
                        "Cannot delete trainer because they are assigned to a fitness class");
            }
        }

        trainerRepository.deleteTrainer(trainerId);
    }
}
