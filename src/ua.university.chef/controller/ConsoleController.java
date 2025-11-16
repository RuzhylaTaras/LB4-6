package ua.university.chef.controller;

import ua.university.chef.controller.command.*;
import ua.university.chef.repository.VegetableRepository;
import ua.university.chef.service.SaladService;
import ua.university.chef.service.StorageService;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class ConsoleController {
    private Scanner scanner;
    private Map<String, Command> commands;

    // Сервіси
    private VegetableRepository vegetableRepository;
    private StorageService storageService;
    private SaladService saladService;

    public ConsoleController() {
        this.scanner = new Scanner(System.in);
        this.commands = new LinkedHashMap<>();

        // Ініціалізуємо сервіси
        this.vegetableRepository = new VegetableRepository();
        this.storageService = new StorageService(vegetableRepository);
        this.saladService = new SaladService();

        initCommands();
    }

    private void initCommands() {
        // Передаємо сервіси та сканер у конструктори команд
        commands.put("1", new CreateSaladCommand(saladService, scanner));
        commands.put("2", new AddIngredientCommand(saladService, storageService, scanner));
        commands.put("3", new ShowSaladCommand(saladService));
        commands.put("4", new CalculateCaloriesCommand(saladService));
        commands.put("5", new SortSaladCommand(saladService, scanner));
        commands.put("6", new FindByCaloriesCommand(saladService, scanner));

        commands.put("help", new HelpCommand(commands));
        commands.put("0", new ExitCommand());
    }

    /**
     * Метод для завантаження даних при старті.
     * @return true, якщо успішно, false, якщо сталася помилка
     */
    private boolean loadData() {
        try {
            storageService.loadVegetablesFromFile("vegetables.txt");
            return true;
        } catch (IOException e) {
            System.err.println("!!! КРИТИЧНА ПОМИЛКА: Неможливо завантажити файл 'vegetables.txt'. " +
                    "Переконайтеся, що він існує в корені проекту.");
            System.err.println("Деталі: " + e.getMessage());
            return false;
        } catch (Exception e) {
            System.err.println("!!! КРИТИЧНА ПОМИЛКА: Помилка при обробці файлу 'vegetables.txt'.");
            System.err.println("Деталі: " + e.getMessage());
            return false;
        }
    }

    public void run() {
        System.out.println("--- Ласкаво просимо до Шеф-кухаря! ---");

        if (!loadData()) {
            System.out.println("Завершення програми через помилку завантаження.");
            return;
        }

        commands.get("help").execute();

        while (true) {
            System.out.print("\nВведіть вашу команду (або 'help' для довідки): ");
            String input = scanner.nextLine().trim();

            Command command = commands.get(input);

            if (command != null) {
                try {
                    command.execute();
                } catch (Exception e) {
                    // На Етапі 5 тут буде логування
                    System.err.println("ПОМИЛКА ВИКОНАННЯ: " + e.getMessage());
                    e.printStackTrace(); // Для налагодження
                }
            } else {
                System.out.println("Невідома команда. Введіть 'help' для списку команд.");
            }
        }
    }
}