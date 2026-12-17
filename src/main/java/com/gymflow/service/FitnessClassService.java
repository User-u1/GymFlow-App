package com.gymflow.service;

import com.gymflow.model.FitnessClass;
import com.gymflow.model.Booking;
import com.gymflow.repository.FitnessClassRepository;
import com.gymflow.repository.TrainerRepository;
import com.gymflow.repository.BookingRepository;
import com.gymflow.util.ValidationUtil;
import java.util.ArrayList;

public class FitnessClassService {

    private FitnessClassRepository classRepository;
    private TrainerRepository trainerRepository;
    private BookingRepository bookingRepository;

    public FitnessClassService() {
        classRepository = new FitnessClassRepository();
        trainerRepository = new TrainerRepository();
        bookingRepository = new BookingRepository();
    }

    public void addClass(FitnessClass fitnessClass) {

        if (fitnessClass == null) {
            throw new IllegalArgumentException("Class cannot be empty");
        }

        if (ValidationUtil.isEmpty(fitnessClass.getClassName())) {
            throw new IllegalArgumentException("Class name cannot be empty");
        }

        if (fitnessClass.getCapacity() <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero");
        }

        if (classRepository.findClassById(fitnessClass.getClassId()) != null) {
            throw new IllegalArgumentException("Class ID already exists");
        }

        if (trainerRepository.findTrainerById(fitnessClass.getTrainerId()) == null) {
            throw new IllegalArgumentException("Selected trainer does not exist");
        }

        classRepository.addClass(fitnessClass);
    }

    public ArrayList<FitnessClass> getAllClasses() {
        return classRepository.getAllClasses();
    }

    public void updateClass(FitnessClass fitnessClass) {

        if (fitnessClass == null) {
            throw new IllegalArgumentException("Class cannot be empty");
        }

        if (classRepository.findClassById(fitnessClass.getClassId()) == null) {
            throw new IllegalArgumentException("Class not found");
        }

        if (ValidationUtil.isEmpty(fitnessClass.getClassName())) {
            throw new IllegalArgumentException("Class name cannot be empty");
        }

        if (fitnessClass.getCapacity() <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero");
        }

        if (trainerRepository.findTrainerById(fitnessClass.getTrainerId()) == null) {
            throw new IllegalArgumentException("Selected trainer does not exist");
        }

        classRepository.updateClass(fitnessClass);
    }

    public void deleteClass(int classId) {

        if (classRepository.findClassById(classId) == null) {
            throw new IllegalArgumentException("Class not found");
        }

        for (Booking booking : bookingRepository.getAllBookings()) {
            if (booking.getClassId() == classId) {
                throw new IllegalArgumentException("Cannot delete class because it has existing bookings");
            }
        }

        classRepository.deleteClass(classId);
    }
}
