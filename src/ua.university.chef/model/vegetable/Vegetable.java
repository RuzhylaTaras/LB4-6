package ua.university.chef.model.vegetable;

import java.util.Objects;

/**
 * Абстрактний базовий клас для всіх овочів.
 * Демонструє ІНКАПСУЛЯЦІЮ (поля приватні, доступ через гетери).
 */
public abstract class Vegetable {
    protected String name;
    protected double caloriesPer100g;

    public Vegetable(String name, double caloriesPer100g) {
        this.name = name;
        this.caloriesPer100g = caloriesPer100g;
    }

    public String getName() {
        return name;
    }

    public double getCaloriesPer100g() {
        return caloriesPer100g;
    }

    /**
     * Абстрактний метод для демонстрації ПОЛІМОРФІЗМУ.
     * Кожен тип овоча поверне свою категорію.
     */
    public abstract String getCategory();

    @Override
    public String toString() {
        return String.format("%s (%.1f ккал/100г) [%s]",
                name, caloriesPer100g, getCategory());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vegetable vegetable = (Vegetable) o;
        return Double.compare(vegetable.caloriesPer100g, caloriesPer100g) == 0 &&
                Objects.equals(name, vegetable.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, caloriesPer100g);
    }
}