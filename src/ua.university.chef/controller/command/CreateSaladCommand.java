package ua.university.chef.controller.command;

import ua.university.chef.service.SaladService;
import java.util.Scanner;

public class CreateSaladCommand implements Command {
    private SaladService saladService;
    private Scanner scanner;

    public CreateSaladCommand(SaladService saladService, Scanner scanner) {
        this.saladService = saladService;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        System.out.print("Введіть назву нового салату: ");
        String name = scanner.nextLine();
        saladService.createSalad(name);
    }

    @Override
    public String getDescription() {
        return "Створити новий салат";
    }
}