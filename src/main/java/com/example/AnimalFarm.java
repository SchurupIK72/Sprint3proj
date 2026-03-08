package com.example;

import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

/**
 * Класс, представляющий ферму с животными
 */
public class AnimalFarm {
    private final List<String> farmAnimals;

    /**
     * Конструктор для создания фермы с животными
     * @param farmAnimals список животных в формате "ВидЖивотного ИмяЖивотного"
     *                    например: "DOG Жучка", "CAT Мурка"
     */
    public AnimalFarm(List<String> farmAnimals) {
        this.farmAnimals = farmAnimals;
    }

    /**
     * Получить список животных на ферме
     * @return список животных
     */
    public List<String> getFarmAnimals() {
        return farmAnimals;
    }

    /**
     * Подсчитывает количество животных каждого вида на ферме
     * @return хеш-таблица с видом животного в качестве ключа и количеством в качестве значения
     */
    public Map<Animal, Integer> countedAnimals() {
        Map<Animal, Integer> animalCount = new HashMap<>();

        for (String entry : farmAnimals) {
            if (entry == null || entry.trim().isEmpty()) {
                System.out.println("Please correct string " + entry + ". Incorrect input data.");
                continue;
            }

            String[] parts = entry.trim().split("\\s+", 2);
            if (parts.length < 1) {
                System.out.println("Please correct string " + entry + ". Incorrect input data.");
                continue;
            }

            Animal animal = Animal.fromString(parts[0]);

            if (animal == Animal.NOT_DEFINED) {
                System.out.println("Please correct string " + entry + ". Incorrect input data.");
            } else {
                animalCount.put(animal, animalCount.getOrDefault(animal, 0) + 1);
            }
        }

        return animalCount;
    }

    /**
     * Возвращает коллекцию всех уникальных имён животных на ферме
     * @return множество уникальных имён животных
     */
    public Set<String> uniqueNames() {
        Set<String> names = new HashSet<>();

        for (String entry : farmAnimals) {
            try {
                if (entry == null || entry.trim().isEmpty()) {
                    System.out.println("Please correct string " + entry + ". Incorrect input data.");
                    continue;
                }

                String[] parts = entry.trim().split("\\s+", 2);
                
                if (parts.length < 2) {
                    System.out.println("Please correct string " + entry + ". Incorrect input data.");
                    continue;
                }

                String name = parts[1];
                names.add(name);
            } catch (Exception e) {
                System.out.println("Please correct string " + entry + ". Incorrect input data.");
            }
        }

        return names;
    }

    /**
     * Добавляет новое животное на ферму с переданным видом и именем
     * @param animal вид животного
     * @param name имя животного
     */
    public void addAnimal(Animal animal, String name) {
        if (animal != null && name != null && !name.trim().isEmpty()) {
            farmAnimals.add(animal.name() + " " + name);
        }
    }

    /**
     * Добавляет новое животное на ферму с переданным видом. Имя животного равно "N"
     * @param animal вид животного
     */
    public void addAnimal(Animal animal) {
        if (animal != null) {
            farmAnimals.add(animal.name() + " N");
        }
    }

    /**
     * Добавляет новое животное на ферму с переданным именем. Вид животного равен NOT_DEFINED
     * @param name имя животного
     */
    public void addAnimal(String name) {
        if (name != null && !name.trim().isEmpty()) {
            farmAnimals.add(Animal.NOT_DEFINED.name() + " " + name);
        }
    }

    /**
     * Возвращает строковое представление животных на ферме в формате вид имя
     * @return строка со списком животных, каждое на отдельной строке
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (String animal : farmAnimals) {
            sb.append(animal).append("\n");
        }
        return sb.toString();
    }
}
