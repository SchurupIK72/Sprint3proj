package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Main application class
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello from Sprint 3 Maven Project!");
        System.out.println();

        // Создание списка животных для фермы
        List<String> animals = new ArrayList<>();
        animals.add("DOG Жучка");
        animals.add("CAT Мурка");
        animals.add("HORSE Сивка");
        animals.add("COW Бурёнка");
        animals.add("CAT Васька");

        // Создание фермы и добавление животных
        AnimalFarm farm = new AnimalFarm(animals);

        System.out.println("=== Животные на ферме ===");
        System.out.println(farm);

        // Добавление новых животных разными способами
        System.out.println("=== Добавление новых животных ===");
        farm.addAnimal(Animal.DOG, "Шарик");
        farm.addAnimal(Animal.HORSE);
        farm.addAnimal("Неизвестное животное");

        System.out.println("=== Обновленный список животных ===");
        System.out.println(farm);

        // Вывод количества животных каждого вида
        System.out.println("=== Количество животных по видам ===");
        Map<Animal, Integer> countedAnimals = farm.countedAnimals();
        for (Map.Entry<Animal, Integer> entry : countedAnimals.entrySet()) {
            System.out.println(entry.getKey().name() + ": " + entry.getValue());
        }

        // Вывод уникальных имен животных
        System.out.println();
        System.out.println("=== Уникальные имена животных ===");
        Set<String> uniqueNames = farm.uniqueNames();
        for (String name : uniqueNames) {
            System.out.println("- " + name);
        }
    }

    public static String getMessage() {
        return "Welcome to Maven!";
    }
}
