package model;

public class OtherAnimal extends Animal {

    public OtherAnimal(int numberOfAnimals) {
        super("Other", numberOfAnimals);
    }

    @Override
    public void displayAnimalDetails() {
        System.out.println("Animal Category: Other");
        super.displayAnimalDetails();
    }
}