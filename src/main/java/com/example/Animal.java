package com.example;

/**
 * Перечисление для представления видов животных
 */
public enum Animal {
    CAT("Кошка"),
    DOG("Собака"),
    HORSE("Лошадь"),
    COW("Корова"),
    NOT_DEFINED("Не определён");

    private final String description;

    Animal(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Преобразует строку в соответствующее значение enum
     * @param value строковое значение животного
     * @return значение enum или NOT_DEFINED если значение не найдено
     */
    public static Animal fromString(String value) {
        if (value == null || value.isEmpty()) {
            return NOT_DEFINED;
        }
        try {
            return Animal.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return NOT_DEFINED;
        }
    }
}
