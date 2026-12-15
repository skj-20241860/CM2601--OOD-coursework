package model;

public class Bird extends Animal {

    public Bird(int numberOfAnimals) {
        super("Bird", numberOfAnimals);
    }

    @Override
    public void displayAnimalDetails() {
        System.out.println("Animal Category: Bird");
        super.displayAnimalDetails();
    }
}