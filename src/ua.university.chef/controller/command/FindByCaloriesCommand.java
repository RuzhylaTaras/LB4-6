package ua.university.chef.controller.command;

import ua.university.chef.model.Ingredient;
import ua.university.chef.service.SaladService;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class FindByCaloriesCommand implements Command {
    private SaladService saladService;
    private Scanner scanner;

    public FindByCaloriesCommand(SaladService saladService, Scanner scanner) {
        this.saladService = saladService;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        if (!saladService.isSaladCreated() || saladService.getSalad().getIngredients().isEmpty()) {
            System.out.println("Салат порожній або не створений.");
            return;
        }

        try {
            System.out.print("Введіть МІНІМАЛЬНУ калорійність (на 100г): ");
            double min = scanner.nextDouble();
            System.out.print("Введіть МАКСИМАЛЬНУ калорійність (на 100г): ");
            double max = scanner.nextDouble();
            scanner.nextLine(); // Очистка буфера

            if (min < 0 || max < min) {
                System.out.println("Неправильний діапазон.");
                return;
            }

            List<Ingredient> found = saladService.findIngredientsByCalorieRange(min, max);

            System.out.printf("\n--- Знайдено інгредієнти в діапазоні [%.1f - %.1f] ккал --- (всього %d)\n", min, max, found.size());
            if (found.isEmpty()) {
                System.out.println("(немає)");
            } else {
                found.forEach(System.out::println);
            }
            System.out.println("-------------------------------------------------");

        } catch (InputMismatchException e) {
            System.out.println("Помилка: введено невірне число.");
            scanner.nextLine(); // Очистка буфера
        }
    }

    @Override
    public String getDescription() {
        return "Знайти інгредієнти в діапазоні калорійності";
    }
}