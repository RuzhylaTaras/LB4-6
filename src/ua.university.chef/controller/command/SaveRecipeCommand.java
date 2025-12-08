package ua.university.chef.controller.command;

import ua.university.chef.repository.RecipeRepository;
import ua.university.chef.service.SaladService;

import java.io.IOException;
import java.util.Scanner;

/**
 * Команда для збереження поточного салату у файл рецепту.
 */
public class SaveRecipeCommand implements Command {

    private RecipeRepository recipeRepository;
    private SaladService saladService;
    private Scanner scanner;

    public SaveRecipeCommand(RecipeRepository recipeRepository, SaladService saladService, Scanner scanner) {
        this.recipeRepository = recipeRepository;
        this.saladService = saladService;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        // Перевіряємо, чи є що зберігати
        if (!saladService.isSaladCreated() || saladService.getSalad().getIngredients().isEmpty()) {
            System.out.println("Салат порожній або не створений. Немає чого зберігати.");
            return;
        }

        System.out.print("Введіть назву файлу для збереження рецепту (напр. 'my_salad.txt'): ");
        String fileName = scanner.nextLine();

        try {
            // Передаємо "кухарю" (SaladService) та "архіваріусу" (RecipeRepository)
            // завдання зберегти поточний салат у файл
            recipeRepository.saveToFile(saladService.getSalad(), fileName);

            System.out.println("Салат '" + saladService.getSalad().getName() +
                    "' успішно збережено у файл: " + fileName);

        } catch (IOException e) {
            System.err.println("Помилка збереження файлу: " + e.getMessage());
        }
    }

    @Override
    public String getDescription() {
        return "Зберегти поточний салат у файл";
    }
}