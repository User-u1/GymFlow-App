package com.gymflow.repository;

import com.gymflow.model.FitnessClass;
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FitnessClassRepository {

    private ArrayList<FitnessClass> classes = new ArrayList<>();

    private final String filePath = "data/classes.txt";

    public FitnessClassRepository() {
        loadClasses();
    }

    public void addClass(FitnessClass fitnessClass) {
        classes.add(fitnessClass);
        saveClasses();
    }

    public ArrayList<FitnessClass> getAllClasses() {
        return classes;
    }

    public FitnessClass findClassById(int classId) {

        for (FitnessClass fitnessClass : classes) {
            if (fitnessClass.getClassId() == classId) {
                return fitnessClass;
            }
        }

        return null;
    }

    public void updateClass(FitnessClass updatedClass) {

        for (int i = 0; i < classes.size(); i++) {

            if (classes.get(i).getClassId() == updatedClass.getClassId()) {
                classes.set(i, updatedClass);
                saveClasses();
                return;
            }
        }
    }

    public void deleteClass(int classId) {

        for (int i = 0; i < classes.size(); i++) {

            if (classes.get(i).getClassId() == classId) {
                classes.remove(i);
                saveClasses();
                return;
            }
        }
    }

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
