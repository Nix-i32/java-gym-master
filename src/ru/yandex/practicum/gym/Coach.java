package ru.yandex.practicum.gym;

import java.util.Objects;
import java.util.Comparator;

public class Coach implements ru.yandex.practicum.gym.Printable, Comparable<Coach> {

    //фамилия
    private String surname;
    //имя
    private String name;
    //отчество
    private String middleName;

    private int totalTraining;

    private int trainingPerWeak;

    public Coach(String surname, String name, String middleName) {
        this.surname = surname;
        this.name = name;
        this.middleName = middleName;
        this.totalTraining = 0;
        this.trainingPerWeak = 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Coach coach = (Coach) o;
        return Objects.equals(surname, coach.surname) && Objects.equals(name, coach.name) && Objects.equals(middleName, coach.middleName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(surname, name, middleName);
    }

    public String getSurname() {
        return surname;
    }

    public String getName() {
        return name;
    }

    public String getMiddleName() {
        return middleName;
    }

    public int getTotalTraining() {
        return totalTraining;
    }

    public int getTrainingPerWeak() {
        return trainingPerWeak;
    }

    public void newTraining() {
        totalTraining++;
        trainingPerWeak++;
    }

    public void resetWeak() {
        trainingPerWeak = 0;
    }

    @Override
    public void print() {
        String initialName = this.name == null ? "" : (" " + this.name.charAt(0) + ".");
        String initialMiddleName = this.middleName == null ? "" : (this.middleName.charAt(0) + ".");
        System.out.print(this.surname + initialName + initialMiddleName);
    }

    @Override
    public int compareTo(Coach o) {
        int result = Integer.compare(o.trainingPerWeak, this.trainingPerWeak); // убывание
        if (result != 0) return result;

        result = this.surname.compareTo(o.surname);
        if (result != 0) return result;

        result = this.name.compareTo(o.name);
        if (result != 0) return result;

        return Objects.compare(this.middleName, o.middleName,
                Comparator.nullsFirst(Comparator.naturalOrder()));
    }
}
