package ua.university.chef.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ua.university.chef.model.Ingredient;
import ua.university.chef.model.vegetable.FruitingVegetable;
import ua.university.chef.model.vegetable.LeafyVegetable;
import ua.university.chef.model.vegetable.RootVegetable;
import ua.university.chef.model.vegetable.Vegetable;

import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SaladServiceTest {

    private SaladService saladService;

    // Створюємо тестові овочі, щоб використовувати їх у тестах
    private final Vegetable carrot = new RootVegetable("Morkva", 41.0); // 41 ккал
    private final Vegetable tomato = new FruitingVegetable("Tomat", 18.0); // 18 ккал
    private final Vegetable spinach = new LeafyVegetable("Shpynat", 23.0); // 23 ккал

    @BeforeEach
    void setUp() {
        saladService = new SaladService();
        saladService.createSalad("Test Salad");
    }

    @Test
    @DisplayName("Перевірка створення салату")
    void testCreateSalad() {
        assertNotNull(saladService.getSalad());
        assertEquals("Test Salad", saladService.getSalad().getName());
        assertTrue(saladService.getSalad().getIngredients().isEmpty());
    }

    @Test
    @DisplayName("Додавання одного інгредієнта")
    void testAddIngredient() {
        saladService.addIngredient(carrot, 100.0);

        List<Ingredient> ingredients = saladService.getSalad().getIngredients();
        assertEquals(1, ingredients.size());
        assertEquals("Morkva", ingredients.get(0).getVegetable().getName());
        assertEquals(100.0, ingredients.get(0).getWeightInGrams());
    }

    @Test
    @DisplayName("Розрахунок калорій: Порожній салат")
    void testCalculateCaloriesEmpty() {
        assertEquals(0.0, saladService.calculateTotalCalories());
    }

    @Test
    @DisplayName("Розрахунок калорій: Один інгредієнт")
    void testCalculateCaloriesSingle() {
        // 100г моркви = 41 ккал
        saladService.addIngredient(carrot, 100.0);
        assertEquals(41.0, saladService.calculateTotalCalories(), 0.01);
    }

    @Test
    @DisplayName("Розрахунок калорій: Комплексний салат")
    void testCalculateCaloriesMultiple() {
        // 100г моркви = 41 ккал
        // 200г томату (18 * 2) = 36 ккал
        // Разом: 77 ккал
        saladService.addIngredient(carrot, 100.0);
        saladService.addIngredient(tomato, 200.0);

        assertEquals(77.0, saladService.calculateTotalCalories(), 0.01);
    }

    @Test
    @DisplayName("Сортування за назвою (Алфавіт)")
    void testSortByName() {
        saladService.addIngredient(tomato, 100);  // T
        saladService.addIngredient(carrot, 100);  // M
        saladService.addIngredient(spinach, 100); // S

        // Очікуваний порядок: M, S, T
        saladService.sortIngredients(Comparator.comparing(i -> i.getVegetable().getName()));

        List<Ingredient> list = saladService.getSalad().getIngredients();
        assertEquals("Morkva", list.get(0).getVegetable().getName());
        assertEquals("Shpynat", list.get(1).getVegetable().getName());
        assertEquals("Tomat", list.get(2).getVegetable().getName());
    }

    @Test
    @DisplayName("Сортування за калорійністю (на 100г)")
    void testSortByCalories() {
        saladService.addIngredient(carrot, 100);  // 41
        saladService.addIngredient(tomato, 100);  // 18
        saladService.addIngredient(spinach, 100); // 23

        // Очікуваний порядок: 18 (Tomat), 23 (Shpynat), 41 (Morkva)
        saladService.sortIngredients(Comparator.comparing(i -> i.getVegetable().getCaloriesPer100g()));

        List<Ingredient> list = saladService.getSalad().getIngredients();
        assertEquals("Tomat", list.get(0).getVegetable().getName());
        assertEquals("Shpynat", list.get(1).getVegetable().getName());
        assertEquals("Morkva", list.get(2).getVegetable().getName());
    }

    @Test
    @DisplayName("Сортування за вагою в салаті")
    void testSortByWeight() {
        saladService.addIngredient(carrot, 500.0);  // Важкий
        saladService.addIngredient(tomato, 50.0);   // Легкий
        saladService.addIngredient(spinach, 150.0); // Середній

        // Очікуваний порядок: 50, 150, 500
        saladService.sortIngredients(Comparator.comparing(Ingredient::getWeightInGrams));

        List<Ingredient> list = saladService.getSalad().getIngredients();
        assertEquals(50.0, list.get(0).getWeightInGrams());
        assertEquals(150.0, list.get(1).getWeightInGrams());
        assertEquals(500.0, list.get(2).getWeightInGrams());
    }

    @Test
    @DisplayName("Пошук за діапазоном: Знайдено декілька")
    void testFindInRangeSuccess() {
        saladService.addIngredient(tomato, 100);  // 18
        saladService.addIngredient(spinach, 100); // 23
        saladService.addIngredient(carrot, 100);  // 41

        // Шукаємо від 10 до 30 (має знайти Томат і Шпинат)
        List<Ingredient> found = saladService.findIngredientsByCalorieRange(10, 30);

        assertEquals(2, found.size());
        assertTrue(found.stream().anyMatch(i -> i.getVegetable().getName().equals("Tomat")));
        assertTrue(found.stream().anyMatch(i -> i.getVegetable().getName().equals("Shpynat")));
    }

    @Test
    @DisplayName("Пошук за діапазоном: Нічого не знайдено")
    void testFindInRangeEmpty() {
        saladService.addIngredient(tomato, 100); // 18

        // Шукаємо дуже калорійні (100+)
        List<Ingredient> found = saladService.findIngredientsByCalorieRange(100, 200);

        assertTrue(found.isEmpty());
    }

    @Test
    @DisplayName("Спроба додати інгредієнт без створення салату")
    void testAddIngredientWithoutSalad() {
        SaladService emptyService = new SaladService();
        // Це не повинно викликати Exception, але і не має нічого робити (або вивести в консоль)
        // Перевіряємо, що метод викликається безпечно
        assertDoesNotThrow(() -> emptyService.addIngredient(carrot, 100));
        assertFalse(emptyService.isSaladCreated());
    }

    @Test
    @DisplayName("Перевірка категорій овочів (Поліморфізм)")
    void testVegetableCategories() {
        assertEquals("Коренеплід", carrot.getCategory());
        assertEquals("Плодовий овоч", tomato.getCategory());
        assertEquals("Листовий овоч", spinach.getCategory());
    }
}