package ru.yandex.practicum.gym;

public enum Age {
    CHILD("Детская"),
    ADULT("Взрослая");

    private final String name;

    Age(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
