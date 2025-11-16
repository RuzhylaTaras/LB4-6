package ua.university.chef.controller.command;

import java.util.Map;

/**
 * Команда "Довідка".
 * Виводить список усіх доступних команд та їх опис.
 */
public class HelpCommand implements Command {

    // Ця команда потребує доступу до списку всіх команд,
    // щоб вона могла їх роздрукувати.
    private Map<String, Command> commands;

    /**
     * Конструктор, що приймає мапу команд з контролера.
     * @param commands Мапа (ключ -> команда)
     */
    public HelpCommand(Map<String, Command> commands) {
        this.commands = commands;
    }

    @Override
    public void execute() {
        System.out.println("\n--- Доступні команди ---");

        // Проходимо по всіх командах і друкуємо їх опис
        // (LinkedHashMap в контролері гарантує порядок)
        commands.forEach((key, command) -> {
            System.out.printf("  %-5s - %s\n", key, command.getDescription());
        });

        System.out.println("-------------------------");
    }

    @Override
    public String getDescription() {
        return "Показати список всіх команд";
    }
}