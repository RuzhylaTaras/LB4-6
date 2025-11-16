package ua.university.chef.controller.command;

import ua.university.chef.service.SaladService;

public class CalculateCaloriesCommand implements Command {
    private SaladService saladService;

    public CalculateCaloriesCommand(SaladService saladService) {
        this.saladService = saladService;
    }

    @Override
    public void execute() {
        if (!saladService.isSaladCreated()) {
            System.out.println("Салат ще не створено.");
            return;
        }
        double totalCalories = saladService.calculateTotalCalories();
        System.out.printf("Загальна калорійність салату: %.2f ккал\n", totalCalories);
    }

    @Override
    public String getDescription() {
        return "Підрахувати загальну калорійність салату";
    }
}