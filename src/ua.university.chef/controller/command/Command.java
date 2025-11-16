package ua.university.chef.controller.command;

/**
 * Інтерфейс для патерну "Команда".
 * Кожна дія, яку може виконати користувач, реалізує цей інтерфейс.
 */
public interface Command {
    /**
     * Виконує команду.
     */
    void execute();

    /**
     * Повертає опис команди для меню довідки.
     * @return опис команди
     */
    String getDescription();
}