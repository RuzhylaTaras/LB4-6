package ua.university.chef.model.vegetable;

/**
 * Клас-спадкоємець (УСПАДКУВАННЯ).
 */
public class RootVegetable extends Vegetable {
    public RootVegetable(String name, double caloriesPer100g) {
        super(name, caloriesPer100g);
    }

    @Override
    public String getCategory() {
        return "Коренеплід";
    }
}