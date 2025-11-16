package ua.university.chef.exception;

// Custom exception
public class VegetableNotFoundException extends RuntimeException {
    public VegetableNotFoundException(String message) {
        super(message);
    }
}