package ua.university.chef.controller.command;

import ua.university.chef.model.Ingredient;
import ua.university.chef.service.SaladService;

import java.util.List;

public class ShowSaladCommand implements Command {
    private SaladService saladService;

    public ShowSaladCommand(SaladService saladService) {
        this.saladService = saladService;
    }

    @Override
    public void execute() {
        if (!saladService.isSaladCreated()) {
            System.out.println("Салат ще не створено.");
            return;
        }

        List<Ingredient> ingredients = saladService.getSalad().getIngredients();
        System.out.println("\n--- Склад салату: '" + saladService.getSalad().getName() + "' ---");
        if (ingredients.isEmpty()) {
            System.out.println("(порожньо)");
        } else {
            ingredients.forEach(System.out::println);
        }
        System.out.println("---------------------------------");
    }

    @Override
    public String getDescription() {
        return "Показати поточний склад салату";
    }
}