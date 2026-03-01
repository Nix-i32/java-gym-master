package ru.yandex.practicum.gym;

import java.util.Set;
import java.util.TreeSet;

public class CoachList implements Printable {
    private final Set<Coach> coachList;

    public CoachList() {
        coachList = new TreeSet<>();
    }

    public CoachList(Set<Coach> coachList) {
        this.coachList = coachList;
    }


    public void addCoach(Coach coach) {
        if (coach == null || coachList.contains(coach)) {
            System.out.println("Тренер уже добавлен в список");
        } else {
            coachList.add(coach);
        }
    }

    @Override
    public void print() {
        System.out.println(".".repeat(40));
        if (coachList.isEmpty()) {
            System.out.println("Список тренеров пуст");
        } else {
            int totalTrainings = 0;
            System.out.println("Список тренеров и количество проведенных тренировок:");
            for (Coach coach : coachList) {
                coach.print();
                //System.out.print(" Тренировки: " + coach.getTrainingPerWeak() + ".");
                //System.out.println();
                System.out.println();
                System.out.println("Тренировки: " + coach.getTrainingPerWeak() + ".");
                System.out.println("-".repeat(20));
                totalTrainings += coach.getTrainingPerWeak();
            }
            System.out.println("Всего на недели тренировок было: " + totalTrainings);
        }
        System.out.println(".".repeat(40));
    }

    public Set<Coach> getCoachList() {
        return coachList;
    }
}
