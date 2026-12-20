package com.gymflow.model;

/**
 * Represents a gym trainer and stores their personal
 * and professional information.
 */
public class Trainer {

    private int trainerId;
    private String name;
    private String email;
    private String phone;
    private String specialisation;
    private String hireDate;

    // Creates a trainer using their ID and personal details.
    public Trainer(int trainerId, String name, String email,
            String phone, String specialisation, String hireDate) {

        this.trainerId = trainerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.specialisation = specialisation;
        this.hireDate = hireDate;
    }

    public int getTrainerId() {
        return trainerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getSpecialisation() {
        return specialisation;
    }

    public String getHireDate() {
        return hireDate;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setSpecialisation(String specialisation) {
        this.specialisation = specialisation;
    }

    public void setHireDate(String hireDate) {
        this.hireDate = hireDate;
    }

    // Returns the trainer ID, name and specialisation for display.
    @Override
    public String toString() {
        return trainerId + " - " + name + " (" + specialisation + ")";
    }
}
