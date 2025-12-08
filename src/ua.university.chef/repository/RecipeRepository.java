package ua.university.chef.repository;

import ua.university.chef.model.Ingredient;
import ua.university.chef.model.Salad;
import ua.university.chef.model.vegetable.Vegetable;
import ua.university.chef.service.StorageService;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Locale;
import java.io.IOException;

/**
 * Відповідає за збереження та завантаження готових рецептів (об'єктів Salad)
 * у файл.
 */
public class RecipeRepository {

    /**
     * Зберігає поточний салат у файл.
     * Формат файлу:
     * НазваСалату
     * НазваОвоча1;Вага1
     * НазваОвоча2;Вага2
     *
     * @param salad    об'єкт Salad для збереження
     * @param filePath шлях до файлу (напр. "my_recipe.txt")
     * @throws IOException
     */
    public void saveToFile(Salad salad, String filePath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            // 1. Записуємо назву салату
            writer.write(salad.getName());
            writer.newLine();

            // 2. Записуємо кожен інгредієнт
            for (Ingredient ingredient : salad.getIngredients()) {
                String line = String.format(Locale.US, "%s;%.1f",
                        ingredient.getVegetable().getName(),
                        ingredient.getWeightInGrams());
                writer.write(line);
                writer.newLine();
            }
        }
    }

    /**
     * Завантажує салат з файлу рецепту.
     *
     * @param filePath       шлях до файлу
     * @param storageService Потрібен для пошуку об'єктів Vegetable за назвою
     * @return новий об'єкт Salad, зібраний з файлу
     * @throws IOException
     */
    public Salad loadFromFile(String filePath, StorageService storageService) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            // 1. Читаємо назву салату
            String saladName = reader.readLine();
            if (saladName == null) {
                throw new IOException("Файл рецепту порожній.");
            }

            Salad salad = new Salad(saladName);

            // 2. Читаємо інгредієнти
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(";");
                if (parts.length != 2) {
                    throw new IOException("Неправильний формат рядка в рецепті: " + line);
                }

                String vegName = parts[0];
                double weight = Double.parseDouble(parts[1]);

                // Використовуємо StorageService, щоб знайти
                // реальний об'єкт Vegetable за назвою
                Vegetable vegetable = storageService.getVegetableByName(vegName);

                Ingredient ingredient = new Ingredient(vegetable, weight);
                salad.addIngredient(ingredient);
            }

            return salad;
        }
        // VegetableNotFoundException (від getVegetableByName) тут не обробляється,
        // бо це RuntimeException, він "пролетить" вище, що нам і потрібно.
    }
}