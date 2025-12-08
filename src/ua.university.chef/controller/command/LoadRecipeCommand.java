package ua.university.chef.controller.command;

import ua.university.chef.model.Salad;
import ua.university.chef.repository.RecipeRepository;
import ua.university.chef.service.SaladService;
import ua.university.chef.service.StorageService;

import java.io.IOException;
import java.util.Scanner;

public class LoadRecipeCommand implements Command {

    private RecipeRepository recipeRepository;
    private SaladService saladService;
    private StorageService storageService; // Потрібен для передачі в репозиторій
    private Scanner scanner;

    public LoadRecipeCommand(RecipeRepository recipeRepository, SaladService saladService,
                             StorageService storageService, Scanner scanner) {
        this.recipeRepository = recipeRepository;
        this.saladService = saladService;
        this.storageService = storageService;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        System.out.print("Введіть назву файлу для завантаження рецепту (напр. 'recipe.txt'): ");
        String fileName = scanner.nextLine();

        try {
            Salad loadedSalad = recipeRepository.loadFromFile(fileName, storageService);

            // ВАЖЛИВО: ми замінюємо поточний салат в сервісі на завантажений
            saladService.setCurrentSalad(loadedSalad); // <-- Потрібно додати цей метод в SaladService!

            System.out.println("Рецепт '" + loadedSalad.getName() + "' успішно завантажено.");

            // Одразу покажемо, що завантажили
            new ShowSaladCommand(saladService).execute();

        } catch (IOException e) {
            System.err.println("Помилка завантаження файлу: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Не вдалося обробити рецепт: " + e.getMessage());
        }
    }

    @Override
    public String getDescription() {
        return "Завантажити рецепт салату з файлу";
    }
}