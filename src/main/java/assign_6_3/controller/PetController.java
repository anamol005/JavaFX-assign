package assign_6_3.controller;

import assign_6_3.model.Pet;

public class PetController {
    private Pet pet;

    public PetController() {
        pet = new Pet();
    }

    public void movePet(double x, double y) {
        pet.move(x, y);
    }

    public double getX() {
        return pet.getX();
    }

    public double getY() {
        return pet.getY();
    }
}
