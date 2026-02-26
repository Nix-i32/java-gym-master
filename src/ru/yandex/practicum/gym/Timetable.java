package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable implements ru.yandex.practicum.gym.Printable {

    private Map<DayOfWeek, Map<TimeOfDay, List<TrainingSession>>> timetable;

    public Timetable() {
        this.timetable = new EnumMap<>(DayOfWeek.class);
        for (DayOfWeek day : DayOfWeek.values()) {
            timetable.put(day, new TreeMap<>());
        }
    }

    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();
        Map<TimeOfDay, List<TrainingSession>> daySchedule = timetable.get(day);

        daySchedule.computeIfAbsent(time, t -> new ArrayList<>()).add(trainingSession);

        trainingSession.getCoach().newTraining();
    }

    public Map<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        return timetable.get(dayOfWeek);
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        return getTrainingSessionsForDay(dayOfWeek).getOrDefault(timeOfDay, null);
    }

    public void printPerDay(DayOfWeek dayOfWeek) {
        Map<TimeOfDay, List<TrainingSession>> timetablePerDay = getTrainingSessionsForDay(dayOfWeek);

        System.out.println("РАСПИСАНИЕ ТРЕНИРОВОК НА " + dayOfWeek.getName().toUpperCase() + ":");
        if (timetablePerDay.isEmpty()) {
            System.out.println("В этот день тренировок нет.");
        } else {
            for (Map.Entry<TimeOfDay, List<TrainingSession>> entry : timetablePerDay.entrySet()) {
                System.out.print("В ");
                entry.getKey().print();
                System.out.print(":");

                System.out.println();

                for (TrainingSession training : entry.getValue()) {
                    training.print();
                }

                System.out.println();
            }
        }
        System.out.println();
    }

    public void printPerDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        List<TrainingSession> trainingSessions = getTrainingSessionsForDayAndTime(dayOfWeek, timeOfDay);

        if (trainingSessions == null || trainingSessions.isEmpty()) {
            System.out.println("В это время тренировок нет");
        } else {
            System.out.print("ТРЕНИРОВКИ В " + dayOfWeek.getName().toUpperCase() + " В ");
            timeOfDay.print();
            System.out.print(":");

            System.out.println();

            for (TrainingSession training : trainingSessions) {
                training.print();
            }

        }
        System.out.println();
        System.out.println();
    }

    public Set<Coach> getAllCoaches() {
        Set<Coach> settOfCoaches = new TreeSet<>();
        for (DayOfWeek day : DayOfWeek.values()) {
            for (List<TrainingSession> listTrainingSessions : timetable.get(day).values()) {
                for (TrainingSession trainingSession : listTrainingSessions) {
                    settOfCoaches.add(trainingSession.getCoach());
                }
            }
        }
        return settOfCoaches;
    }

    public CoachList createCoachListFromTimetable() {
        return new CoachList(getAllCoaches());
    }

    public void getCountByCoaches() {
        createCoachListFromTimetable().print();
    }

    @Override
    public void print() {
        System.out.println(".".repeat(40));
        System.out.println("Расписание на всю неделю: ");
        System.out.println();
        for (DayOfWeek day : DayOfWeek.values()) {
            printPerDay(day);
        }
        System.out.println(".".repeat(40));
    }

    public void clear() {
        for (Coach coach : getAllCoaches()) {
            coach.resetWeak();
        }

        timetable = new EnumMap<>(DayOfWeek.class);
        for (DayOfWeek day : DayOfWeek.values()) {
            timetable.put(day, new TreeMap<>());
        }
    }
}
