package ua.university.chef.repository;

import ua.university.chef.exception.InvalidDataFormatException;
import ua.university.chef.model.vegetable.FruitingVegetable;
import ua.university.chef.model.vegetable.LeafyVegetable;
import ua.university.chef.model.vegetable.RootVegetable;
import ua.university.chef.model.vegetable.Vegetable;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Відповідає за завантаження даних з файлів.
 * Реалізує вимогу "використовувати файли для збереження параметрів ініціалізації".
 */
public class VegetableRepository {

    /**
     * Завантажує список овочів з файлу.
     * @param filePath шлях до файлу (напр. "vegetables.txt")
     * @return список об'єктів Овочів
     * @throws IOException якщо файл не знайдено або пошкоджено
     */
    public List<Vegetable> loadFromFile(String filePath) throws IOException {
        List<Vegetable> vegetables = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue; // Пропустити порожні рядки
                }

                String[] parts = line.split(";");
                if (parts.length != 3) {
                    throw new InvalidDataFormatException("Неправильний формат рядка: " + line);
                }

                String type = parts[0];
                String name = parts[1];
                double calories = Double.parseDouble(parts[2]);

                Vegetable vegetable = createVegetable(type, name, calories);
                vegetables.add(vegetable);
            }
        }
        return vegetables;
    }

    /**
     * Приватний метод-фабрика для створення об'єктів
     * правильного підкласу на основі даних з файлу.
     */
    private Vegetable createVegetable(String type, String name, double calories) {
        switch (type) {
            case "RootVegetable":
                return new RootVegetable(name, calories);
            case "LeafyVegetable":
                return new LeafyVegetable(name, calories);
            case "FruitingVegetable":
                return new FruitingVegetable(name, calories);
            default:
                throw new InvalidDataFormatException("Невідомий тип овоча: " + type);
        }
    }
}