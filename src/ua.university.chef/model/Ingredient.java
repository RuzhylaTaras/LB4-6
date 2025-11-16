package ua.university.chef.model;

import ua.university.chef.model.vegetable.Vegetable;

/**
 * Клас, що поєднує Овоч та його вагу.
 * Демонструє КОМПОЗИЦІЮ (Інгредієнт "складається" з Овоча).
 */
public class Ingredient {
    private Vegetable vegetable;
    private double weightInGrams;

    public Ingredient(Vegetable vegetable, double weightInGrams) {
        this.vegetable = vegetable;
        this.weightInGrams = weightInGrams;
    }

    public Vegetable getVegetable() {
        return vegetable;
    }

    public double getWeightInGrams() {
        return weightInGrams;
    }

    /**
     * Розраховує калорійність конкретно цього інгредієнта в салаті.
     */
    public double getTotalCalories() {
        return (vegetable.getCaloriesPer100g() / 100.0) * weightInGrams;
    }

    @Override
    public String toString() {
        return String.format("%s - %.1f г (%.1f ккал)",
                vegetable.getName(), weightInGrams, getTotalCalories());
    }
}