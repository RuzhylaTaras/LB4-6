package ua.university.chef.controller.command;

/**
 * Команда "Вихід".
 * Завершує виконання програми.
 */
public class ExitCommand implements Command {

    @Override
    public void execute() {
        System.out.println("Дякуємо за роботу! Завершення програми...");
        // System.exit(0) - це надійний спосіб зупинити JVM
        System.exit(0);
    }

    @Override
    public String getDescription() {
        return "Вихід з програми";
    }
}