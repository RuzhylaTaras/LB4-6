package ua.university.chef.service;

import ua.university.chef.model.Ingredient;
import ua.university.chef.model.Salad;
import ua.university.chef.model.vegetable.Vegetable;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Головний сервіс, що інкапсулює всю бізнес-логіку роботи з салатом.
 */
public class SaladService {
    private Salad salad;

    public void createSalad(String name) {
        this.salad = new Salad(name);
        System.out.println("Новий салат '" + name + "' створено.");
    }

    public boolean isSaladCreated() {
        return salad != null;
    }

    public Salad getSalad() {
        return salad;
    }

    public void addIngredient(Vegetable vegetable, double weight) {
        if (!isSaladCreated()) {
            System.out.println("Спочатку створіть салат!");
            return;
        }
        Ingredient ingredient = new Ingredient(vegetable, weight);
        salad.addIngredient(ingredient);
    }

    public double calculateTotalCalories() {
        if (!isSaladCreated()) return 0;

        return salad.getIngredients().stream()
                .mapToDouble(Ingredient::getTotalCalories)
                .sum();
    }


    public void setCurrentSalad(Salad salad) {
        this.salad = salad;
    }

    /**
     * Сортує інгредієнти.
     * Демонструє ПОЛІМОРФІЗМ: ми передаємо *різні* компаратори (поведінки)
     * в той самий метод.
     */
    public void sortIngredients(Comparator<Ingredient> comparator) {
        if (!isSaladCreated()) return;
        salad.getIngredients().sort(comparator);
    }

    /**
     * Знаходить інгредієнти за діапазоном калорійності (на 100г).
     */
    public List<Ingredient> findIngredientsByCalorieRange(double min, double max) {
        if (!isSaladCreated()) return List.of(); // Повернути порожній список

        return salad.getIngredients().stream()
                .filter(ing -> {
                    double calories = ing.getVegetable().getCaloriesPer100g();
                    return calories >= min && calories <= max;
                })
                .collect(Collectors.toList());
    }
}