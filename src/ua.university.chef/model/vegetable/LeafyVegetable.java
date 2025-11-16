package ua.university.chef.model.vegetable;

public class LeafyVegetable extends Vegetable {
    public LeafyVegetable(String name, double caloriesPer100g) {
        super(name, caloriesPer100g);
    }

    @Override
    public String getCategory() {
        return "Листовий овоч";
    }
}