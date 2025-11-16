package ua.university.chef.controller.command;

import ua.university.chef.model.Ingredient;
import ua.university.chef.service.SaladService;

import java.util.Comparator;
import java.util.Scanner;

public class SortSaladCommand implements Command {
    private SaladService saladService;
    private Scanner scanner;

    public SortSaladCommand(SaladService saladService, Scanner scanner) {
        this.saladService = saladService;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        if (!saladService.isSaladCreated() || saladService.getSalad().getIngredients().isEmpty()) {
            System.out.println("Салат порожній або не створений. Немає що сортувати.");
            return;
        }

        System.out.println("Оберіть параметр для сортування:");
        System.out.println("1 - За назвою овоча (А-Я)");
        System.out.println("2 - За калорійністю на 100г (зростання)");
        System.out.println("3 - За вагою в салаті (зростання)");
        System.out.print("Ваш вибір: ");

        String choice = scanner.nextLine();
        Comparator<Ingredient> comparator = null;

        switch (choice) {
            case "1":
                comparator = Comparator.comparing(ing -> ing.getVegetable().getName());
                System.out.println("Салат відсортовано за назвою.");
                break;
            case "2":
                comparator = Comparator.comparing(ing -> ing.getVegetable().getCaloriesPer100g());
                System.out.println("Салат відсортовано за калорійністю.");
                break;
            case "3":
                comparator = Comparator.comparing(Ingredient::getWeightInGrams);
                System.out.println("Салат відсортовано за вагою.");
                break;
            default:
                System.out.println("Невірний вибір. Сортування скасовано.");
                return;
        }

        saladService.sortIngredients(comparator);
        // Одразу покажемо результат
        new ShowSaladCommand(saladService).execute();
    }

    @Override
    public String getDescription() {
        return "Сортувати інгредієнти в салаті";
    }
}