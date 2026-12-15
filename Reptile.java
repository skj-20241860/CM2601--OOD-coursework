package model;

public class Reptile extends Animal {

    public Reptile(int numberOfAnimals) {
        super("Reptile", numberOfAnimals);
    }

    @Override
    public void displayAnimalDetails() {
        System.out.println("Animal Category: Reptile");
        super.displayAnimalDetails();
    }
}