package ua.university.chef.service;

import ua.university.chef.exception.VegetableNotFoundException;
import ua.university.chef.model.vegetable.Vegetable;
import ua.university.chef.repository.VegetableRepository;

import java.io.IOException;
import java.util.List;

/**
 * Сервіс для керування "коморою" (доступними овочами).
 * Інкапсулює логіку завантаження та пошуку овочів.
 */
public class StorageService {
    private final VegetableRepository repository;
    private List<Vegetable> availableVegetables;

    public StorageService(VegetableRepository repository) {
        this.repository = repository;
    }

    /**
     * Завантажує овочі в пам'ять (кеш) при старті програми.
     */
    public void loadVegetablesFromFile(String path) throws IOException {
        this.availableVegetables = repository.loadFromFile(path);
        System.out.println("Комору завантажено. Доступно " + availableVegetables.size() + " овочів.");
    }

    public List<Vegetable> getAvailableVegetables() {
        return availableVegetables;
    }

    /**
     * Шукає овоч у коморі за назвою (без врахування регістру).
     */
    public Vegetable getVegetableByName(String name) {
        return availableVegetables.stream()
                .filter(v -> v.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new VegetableNotFoundException("Овоч '" + name + "' не знайдено в коморі"));
    }
}