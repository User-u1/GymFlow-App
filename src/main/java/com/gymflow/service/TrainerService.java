package com.gymflow.service;

import com.gymflow.model.Trainer;
import com.gymflow.model.FitnessClass;
import com.gymflow.repository.TrainerRepository;
import com.gymflow.repository.FitnessClassRepository;
import com.gymflow.util.ValidationUtil;
import java.util.ArrayList;

/**
 * Handles the main operations for managing gym trainers.
 * Checks trainer information before allowing records to be added, updated or
 * deleted.
 */
public class TrainerService {

    private TrainerRepository trainerRepository;
    private FitnessClassRepository fitnessClassRepository;

    /**
     * Creates the repositories needed to manage trainers and check their assigned
     * fitness classes.
     */
    public TrainerService() {
        trainerRepository = new TrainerRepository();
        fitnessClassRepository = new FitnessClassRepository();
    }

    /**
     * Validates the trainer details before adding a new trainer.
     * Checks that the ID is unique and that the name and email have been entered
     * correctly.
     */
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

    // Returns all trainers currently stored in the repository.
    public ArrayList<Trainer> getAllTrainers() {
        return trainerRepository.getAllTrainers();
    }

    /**
     * Validates the updated trainer details before saving them.
     * Checks that the trainer exists and that the required information is valid.
     */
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

    /**
     * Checks whether a trainer can be deleted.
     * A trainer cannot be removed while they are assigned to an existing fitness
     * class.
     */
    public void deleteTrainer(int trainerId) {

        if (trainerId <= 0) {
            throw new IllegalArgumentException("Trainer ID must be greater than zero");
        }

        if (trainerRepository.findTrainerById(trainerId) == null) {
            throw new IllegalArgumentException("Trainer not found");
        }

        // Checks whether the trainer is assigned to any fitness class.
        for (FitnessClass fitnessClass : fitnessClassRepository.getAllClasses()) {
            if (fitnessClass.getTrainerId() == trainerId) {
                throw new IllegalArgumentException(
                        "Cannot delete trainer because they are assigned to a fitness class");
            }
        }

        trainerRepository.deleteTrainer(trainerId);
    }
}
