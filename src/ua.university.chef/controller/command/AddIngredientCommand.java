package ua.university.chef.controller.command;

import ua.university.chef.exception.VegetableNotFoundException;
import ua.university.chef.model.vegetable.Vegetable;
import ua.university.chef.service.SaladService;
import ua.university.chef.service.StorageService;

import java.util.InputMismatchException;
import java.util.Scanner;

public class AddIngredientCommand implements Command {
    private SaladService saladService;
    private StorageService storageService;
    private Scanner scanner;

    public AddIngredientCommand(SaladService saladService, StorageService storageService, Scanner scanner) {
        this.saladService = saladService;
        this.storageService = storageService;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        if (!saladService.isSaladCreated()) {
            System.out.println("Помилка: салат не створено. Спочатку викличте команду 'Створити'.");
            return;
        }

        System.out.println("\n--- Доступні овочі в коморі ---");
        storageService.getAvailableVegetables().forEach(System.out::println);
        System.out.println("---------------------------------");

        try {
            System.out.print("Введіть назву овоча: ");
            String name = scanner.nextLine();

            // Перевірка, чи овоч існує
            Vegetable vegetable = storageService.getVegetableByName(name);

            System.out.print("Введіть вагу в грамах: ");
            double weight = scanner.nextDouble();
            scanner.nextLine(); // Очистка буфера

            if (weight <= 0) {
                System.out.println("Помилка: вага повинна бути більше нуля.");
                return;
            }

            saladService.addIngredient(vegetable, weight);
            System.out.printf("Додано: %s, %.1f г\n", vegetable.getName(), weight);

        } catch (VegetableNotFoundException e) {
            System.out.println("Помилка: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Помилка: введено неправильне число для ваги.");
            scanner.nextLine(); // Очистка буфера
        }
    }

    @Override
    public String getDescription() {
        return "Додати інгредієнт до салату";
    }
}