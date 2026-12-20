package com.gymflow.repository;

import com.gymflow.model.FitnessClass;
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Handles the storage and retrieval of fitness class records.
 * Class information is saved in a text file so it can be loaded again when the
 * application is restarted.
 */
public class FitnessClassRepository {

    private ArrayList<FitnessClass> classes = new ArrayList<>();

    private final String filePath = "data/classes.txt";

    // Loads the saved fitness classes when the repository is created.
    public FitnessClassRepository() {
        loadClasses();
    }

    // Adds a new fitness class and saves the updated list.
    public void addClass(FitnessClass fitnessClass) {
        classes.add(fitnessClass);
        saveClasses();
    }

    // Returns all fitness classes currently stored.
    public ArrayList<FitnessClass> getAllClasses() {
        return classes;
    }

    /**
     * Searches for a fitness class using its ID.
     * Returns null if no matching class is found.
     */
    public FitnessClass findClassById(int classId) {

        for (FitnessClass fitnessClass : classes) {
            if (fitnessClass.getClassId() == classId) {
                return fitnessClass;
            }
        }

        return null;
    }

    /**
     * Finds a class by its ID, replaces it with the updated version and saves the
     * changes.
     */
    public void updateClass(FitnessClass updatedClass) {

        for (int i = 0; i < classes.size(); i++) {

            if (classes.get(i).getClassId() == updatedClass.getClassId()) {
                classes.set(i, updatedClass);
                saveClasses();
                return;
            }
        }
    }

    // Removes a fitness class using its ID and saves the changes.
    public void deleteClass(int classId) {

        for (int i = 0; i < classes.size(); i++) {

            if (classes.get(i).getClassId() == classId) {
                classes.remove(i);
                saveClasses();
                return;
            }
        }
    }

    /**
     * Writes all fitness classes to the text file.
     * Each class is stored on a separate line, with its fields separated by the |
     * character.
     */
    private void saveClasses() {

        File file = new File(filePath);
        File directory = file.getParentFile();

        if (!directory.exists()) {
            directory.mkdirs();
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {

            for (FitnessClass fitnessClass : classes) {

                writer.println(
                        fitnessClass.getClassId() + "|" +
                                fitnessClass.getClassName() + "|" +
                                fitnessClass.getTrainerId() + "|" +
                                fitnessClass.getDate() + "|" +
                                fitnessClass.getTime() + "|" +
                                fitnessClass.getCapacity() + "|" +
                                fitnessClass.getDescription());
            }

            if (writer.checkError()) {
                throw new IOException("Could not write fitness class data.");
            }

        } catch (IOException e) {
            throw new RuntimeException("Could not save fitness classes.", e);
        }
    }

    /**
     * Reads the saved fitness classes from the text file.
     * Invalid records are skipped so that other records can still load.
     */
    private void loadClasses() {

        File file = new File(filePath);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] details = line.split("\\|", -1);

                if (details.length == 7) {

                    try {

                        FitnessClass fitnessClass = new FitnessClass(
                                Integer.parseInt(details[0]),
                                details[1],
                                Integer.parseInt(details[2]),
                                details[3],
                                details[4],
                                Integer.parseInt(details[5]),
                                details[6]);

                        classes.add(fitnessClass);

                    } catch (NumberFormatException e) {
                        System.out.println("Skipping invalid fitness class record: " + line);
                    }
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Could not load fitness classes.", e);
        }
    }
}
