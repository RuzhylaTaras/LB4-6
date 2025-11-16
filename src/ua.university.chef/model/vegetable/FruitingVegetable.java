package ua.university.chef.model.vegetable;

public class FruitingVegetable extends Vegetable {
    public FruitingVegetable(String name, double caloriesPer100g) {
        super(name, caloriesPer100g);
    }

    @Override
    public String getCategory() {
        return "Плодовий овоч";
    }
}