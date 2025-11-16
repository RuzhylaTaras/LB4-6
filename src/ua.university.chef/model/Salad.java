package ua.university.chef.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Клас-контейнер для салату.
 * Демонструє АГРЕГАЦІЮ (Салат "має" список Інгредієнтів).
 */
public class Salad {
    private String name;
    private List<Ingredient> ingredients;

    public Salad(String name) {
        this.name = name;
        this.ingredients = new ArrayList<>();
    }

    public void addIngredient(Ingredient ingredient) {
        ingredients.add(ingredient);
    }

    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    public String getName() {
        return name;
    }
}