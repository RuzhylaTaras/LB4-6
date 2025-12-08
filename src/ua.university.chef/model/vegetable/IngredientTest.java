package ua.university.chef.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ua.university.chef.model.vegetable.RootVegetable;
import ua.university.chef.model.vegetable.Vegetable;

import static org.junit.jupiter.api.Assertions.*;

class IngredientTest {

    @Test
    @DisplayName("Розрахунок калорій інгредієнта (стандартний випадок)")
    void testCaloriesCalculation() {
        Vegetable veg = new RootVegetable("TestVeg", 50.0); // 50 ккал на 100г
        Ingredient ingredient = new Ingredient(veg, 200.0); // 200 грам

        // Очікуємо: (50 / 100) * 200 = 100 ккал
        assertEquals(100.0, ingredient.getTotalCalories(), 0.001);
    }

    @Test
    @DisplayName("Розрахунок калорій для маленької ваги")
    void testSmallWeight() {
        Vegetable veg = new RootVegetable("TestVeg", 100.0); // 100 ккал на 100г
        Ingredient ingredient = new Ingredient(veg, 5.0); // 5 грам

        // Очікуємо: (100 / 100) * 5 = 5 ккал
        assertEquals(5.0, ingredient.getTotalCalories(), 0.001);
    }

    @Test
    @DisplayName("Розрахунок калорій для 0 грам")
    void testZeroWeight() {
        Vegetable veg = new RootVegetable("TestVeg", 100.0);
        Ingredient ingredient = new Ingredient(veg, 0.0);

        assertEquals(0.0, ingredient.getTotalCalories());
    }
}