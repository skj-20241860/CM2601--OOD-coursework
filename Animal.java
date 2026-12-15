package model;

public class Animal implements AnimalDetails {

    private String animalType;
    private int numberOfAnimals;

    public Animal(String animalType, int numberOfAnimals) {
        this.animalType = animalType;
        this.numberOfAnimals = numberOfAnimals;
    }

    public String getAnimalType() {
        return animalType;
    }

    public int getNumberOfAnimals() {
        return numberOfAnimals;
    }

    public void setAnimalType(String animalType) {
        this.animalType = animalType;
    }

    public void setNumberOfAnimals(int numberOfAnimals) {
        this.numberOfAnimals = numberOfAnimals;
    }

    @Override
    public void displayAnimalDetails() {
        System.out.println("Animal Type: " + animalType);
        System.out.println("Number of Animals: " + numberOfAnimals);
    }
}