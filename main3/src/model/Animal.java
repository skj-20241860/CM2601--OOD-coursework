package model;

public class Animal {

    private String animalType;
    private int numberOfAnimals;

    // Constructor
    public Animal(String animalType, int numberOfAnimals) {
        this.animalType = animalType;
        this.numberOfAnimals = numberOfAnimals;
    }

    // Getters
    public String getAnimalType() {
        return animalType;
    }

    public int getNumberOfAnimals() {
        return numberOfAnimals;
    }

    // Setters
    public void setAnimalType(String animalType) {
        this.animalType = animalType;
    }

    public void setNumberOfAnimals(int numberOfAnimals) {
        this.numberOfAnimals = numberOfAnimals;
    }

    // Display animal information
    public void displayAnimalDetails() {
        System.out.println("Animal Type: " + animalType);
        System.out.println("Number of Animals: " + numberOfAnimals);
    }
}