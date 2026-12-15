package model;

public class Mammal extends Animal {

    public Mammal(int numberOfAnimals) {
        super("Mammal", numberOfAnimals);
    }

    @Override
    public void displayAnimalDetails() {
        System.out.println("Animal Category: Mammal");
        super.displayAnimalDetails();
    }
}