package ru.yandex.practicum.gym;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;


import java.time.MonthDay;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);
        TrainingSession trainingSession = null;

        //Проверка тренировки в понедельник.
        Map<TimeOfDay, List<TrainingSession>> timetablePerDay = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        for (Map.Entry<TimeOfDay, List<TrainingSession>> entry : timetablePerDay.entrySet()) {
            List<TrainingSession> listTrainings = entry.getValue();
            for (TrainingSession session : listTrainings) {
                trainingSession = session;
            }
        }
        assertTrue(singleTrainingSession.equals(trainingSession), "Это разные объекты!");
        timetable.printPerDay(DayOfWeek.MONDAY);

        //Проверка появилась ли тренировки во вторник
        Map<TimeOfDay, List<TrainingSession>> tuesdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        assertTrue(tuesdaySessions.isEmpty(), "Во вторник не должно быть тренировок");
        timetable.printPerDay(DayOfWeek.TUESDAY);


    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        TrainingSession trainingSession = null;

        //Проверка тренировки в понедельник.
        List<TrainingSession> listTrainings = null;
        Map<TimeOfDay, List<TrainingSession>> timetablePerDay = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        for (Map.Entry<TimeOfDay, List<TrainingSession>> entry : timetablePerDay.entrySet()) {
            listTrainings = entry.getValue();
            for (TrainingSession session : listTrainings) {
                trainingSession = session;
            }
        }
        assertTrue(mondayChildTrainingSession.equals(trainingSession), "Это разные объекты!");
        timetable.printPerDay(DayOfWeek.MONDAY);

        assertEquals(1, listTrainings.size(), "Должно быть одинаковое количество тренировок");

        //Проверка тренировок в Четверг. Тренировки изначально отсортированы, а ArrayList сохраняет последовательность
        //добавления в лист, что позволяет сделать сравнение
        Map<TimeOfDay, List<TrainingSession>> thursdaySessions
                = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);
        List<TrainingSession> listToGet = new ArrayList<>();
        for (Map.Entry<TimeOfDay, List<TrainingSession>> entry : thursdaySessions.entrySet()) {
            for (TrainingSession sessionFromMap : entry.getValue()) {
                listToGet.add(sessionFromMap);
            }
        }

        assertSame(thursdayChildTrainingSession, listToGet.get(0), "Разные тренировки!");
        assertSame(thursdayAdultTrainingSession, listToGet.get(1), "Разные тренировки!");
        assertEquals(2, thursdaySessions.size(), "Должно быть одинаковое количество тренировок");
        timetable.printPerDay(DayOfWeek.THURSDAY);

        //Проверка, что тренировок в Четверг нет
        Map<TimeOfDay, List<TrainingSession>> tuesdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        assertTrue(tuesdaySessions.isEmpty(), "Тренировок во вторник не должно быть!");
        timetable.printPerDay(DayOfWeek.TUESDAY);
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверка, что вернулось только одно занятие в 13:00 в понедельник
        Map<TimeOfDay, List<TrainingSession>> timetablePerDay = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        List<TrainingSession> mondaySessions = timetablePerDay.get(new TimeOfDay(13, 0));
        assertEquals(1, mondaySessions.size(), "Тренировок должно быть одинаковое количество");

        //Проверка, что в 14:00 занятий в понедельник нет
        assertSame(singleTrainingSession, mondaySessions.get(0), "Это разные тренировки!");
        mondaySessions = timetablePerDay.get(new TimeOfDay(14, 0));
        assertNull(mondaySessions, "Тренировок должно быть одинаковое количество");
        timetable.printPerDay(DayOfWeek.MONDAY);
    }

    @Test
    void testGetCoachTrainersForWeak() {
        Timetable timetable = new Timetable();

        Coach coach1 = new Coach("Иванов", "Иван", "Петрович");
        Coach coach2 = new Coach("Петрова", "Мария", "Сергеевна");
        Coach coach3 = new Coach("Сидоров", "Петр", null);

        Group yoga = new Group("Йога", Age.ADULT, 60);
        Group crossfit = new Group("CrossFit", Age.ADULT, 90);
        Group boxing = new Group("Бокс", Age.ADULT, 60);

        TimeOfDay t0900 = new TimeOfDay(9, 0);
        TimeOfDay t1800 = new TimeOfDay(18, 0);
        TimeOfDay t2000 = new TimeOfDay(20, 0);

        timetable.addNewTrainingSession(new TrainingSession(yoga, coach1, DayOfWeek.MONDAY, t0900));
        timetable.addNewTrainingSession(new TrainingSession(crossfit, coach2, DayOfWeek.MONDAY, t1800));
        timetable.addNewTrainingSession(new TrainingSession(boxing, coach3, DayOfWeek.MONDAY, t2000));
        timetable.addNewTrainingSession(new TrainingSession(yoga, coach1, DayOfWeek.TUESDAY, t0900));
        timetable.addNewTrainingSession(new TrainingSession(crossfit, coach2, DayOfWeek.TUESDAY, t1800));
        timetable.addNewTrainingSession(new TrainingSession(yoga, coach1, DayOfWeek.WEDNESDAY, t0900));

        //Проверка на общее количество тренировок
        CoachList allCoaches = timetable.createCoachListFromTimetable();
        int totalTrainingsPerWeak = 0;
        for (Coach coach : allCoaches.getCoachList()) {
            totalTrainingsPerWeak += coach.getTrainingPerWeak();
        }
        assertEquals(6, totalTrainingsPerWeak, "Разное количество тренировок за неделю!");

        //Проверка нужного порядка тренеров
        ArrayList<Coach> allCoachesList = new ArrayList<>(allCoaches.getCoachList());
        assertSame(coach1, allCoachesList.get(0), "Разные коучи");
        assertSame(coach2, allCoachesList.get(1), "Разные коучи");
        assertSame(coach3, allCoachesList.get(2), "Разные коучи");

        timetable.getCountByCoaches();
    }

    @Test
    void testTimeTableClear() {
        Timetable timetable = new Timetable();

        Coach coach1 = new Coach("Иванов", "Иван", "Петрович");
        Coach coach2 = new Coach("Петрова", "Мария", "Сергеевна");

        Group yoga = new Group("Йога", Age.ADULT, 60);
        Group crossfit = new Group("CrossFit", Age.ADULT, 90);

        TimeOfDay t0900 = new TimeOfDay(9, 0);
        TimeOfDay t1800 = new TimeOfDay(18, 0);

        timetable.addNewTrainingSession(new TrainingSession(yoga, coach1, DayOfWeek.MONDAY, t0900));
        timetable.addNewTrainingSession(new TrainingSession(crossfit, coach2, DayOfWeek.MONDAY, t1800));
        timetable.addNewTrainingSession(new TrainingSession(yoga, coach1, DayOfWeek.TUESDAY, t0900));
        timetable.addNewTrainingSession(new TrainingSession(crossfit, coach2, DayOfWeek.WEDNESDAY, t1800));
        timetable.addNewTrainingSession(new TrainingSession(yoga, coach1, DayOfWeek.THURSDAY, t0900));

        //Проверка очистки расписания
        Map<TimeOfDay, List<TrainingSession>> timetablePerDay = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        assertFalse(timetablePerDay.isEmpty(), "Не должен быть пуст!");
        timetablePerDay = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        assertFalse(timetablePerDay.isEmpty(), "Не должен быть пуст!");
        timetablePerDay = timetable.getTrainingSessionsForDay(DayOfWeek.WEDNESDAY);
        assertFalse(timetablePerDay.isEmpty(), "Не должен быть пуст!");
        timetablePerDay = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);
        assertFalse(timetablePerDay.isEmpty(), "Не должен быть пуст!");

        timetable.print();
        timetable.clear();

        boolean isClear = true;
        for (DayOfWeek day : DayOfWeek.values()) {
            if (!timetable.getTrainingSessionsForDay(day).isEmpty()) {
                isClear = false;
                break;
            }
        }
        assertTrue(isClear, "Таблица должна быть пустой");
        timetable.print();
    }

    @Test
    void testCoachTrainersResetPerWeak() {
        Timetable timetable = new Timetable();

        Coach coachVolkov = new Coach("Волков", "Дмитрий", "Алексеевич");
        Coach coachSokolova = new Coach("Соколова", "Елена", "Игоревна");
        Coach coachMorozov = new Coach("Морозов", "Андрей", null);

        Group fitness = new Group("Фитнес", Age.ADULT, 60);
        Group pilates = new Group("Пилатес", Age.ADULT, 55);
        Group boxing = new Group("Бокс", Age.ADULT, 90);

        TimeOfDay morning = new TimeOfDay(10, 0);
        TimeOfDay evening = new TimeOfDay(19, 0);

        timetable.addNewTrainingSession(new TrainingSession(fitness, coachVolkov, DayOfWeek.MONDAY, morning));
        timetable.addNewTrainingSession(new TrainingSession(pilates, coachSokolova, DayOfWeek.MONDAY, evening));
        timetable.addNewTrainingSession(new TrainingSession(fitness, coachVolkov, DayOfWeek.TUESDAY, morning));
        timetable.addNewTrainingSession(new TrainingSession(boxing, coachMorozov, DayOfWeek.TUESDAY, evening));
        timetable.addNewTrainingSession(new TrainingSession(pilates, coachSokolova, DayOfWeek.WEDNESDAY, morning));
        timetable.addNewTrainingSession(new TrainingSession(fitness, coachVolkov, DayOfWeek.THURSDAY, evening));

        //Проверка на общее количество тренировок
        CoachList allCoaches = timetable.createCoachListFromTimetable();
        int totalTrainingsPerWeak = 0;
        for (Coach coach : allCoaches.getCoachList()) {
            totalTrainingsPerWeak += coach.getTrainingPerWeak();
        }
        assertEquals(6, totalTrainingsPerWeak, "Разное количество тренировок за неделю!");

        //Проверка количество проведенных тренировок у коуч
        assertEquals(3, coachVolkov.getTrainingPerWeak(),
                "Должно быть одинаковое количество тренировок");
        assertEquals(3, coachVolkov.getTotalTraining(),
                "Должно быть одинаковое количество тренировок");
        assertEquals(2, coachSokolova.getTrainingPerWeak(),
                "Должно быть одинаковое количество тренировок");
        assertEquals(2, coachSokolova.getTotalTraining(),
                "Должно быть одинаковое количество тренировок");
        assertEquals(1, coachMorozov.getTrainingPerWeak(),
                "Должно быть одинаковое количество тренировок");
        assertEquals(1, coachMorozov.getTotalTraining(),
                "Должно быть одинаковое количество тренировок");

        timetable.getCountByCoaches();
        timetable.clear();

        //После отчистки. Общее
        totalTrainingsPerWeak = 0;
        for (Coach coach : allCoaches.getCoachList()) {
            totalTrainingsPerWeak += coach.getTrainingPerWeak();
        }
        assertEquals(0, totalTrainingsPerWeak, "Разное количество тренировок за неделю!");

        //После отчистки. Для каждого
        assertEquals(0, coachVolkov.getTrainingPerWeak(),
                "Должно быть одинаковое количество тренировок");
        assertEquals(3, coachVolkov.getTotalTraining(),
                "Должно быть одинаковое количество тренировок");
        assertEquals(0, coachSokolova.getTrainingPerWeak(),
                "Должно быть одинаковое количество тренировок");
        assertEquals(2, coachSokolova.getTotalTraining(),
                "Должно быть одинаковое количество тренировок");
        assertEquals(0, coachMorozov.getTrainingPerWeak(),
                "Должно быть одинаковое количество тренировок");
        assertEquals(1, coachMorozov.getTotalTraining(),
                "Должно быть одинаковое количество тренировок");

        timetable.getAllCoaches();

        //Проверка, что на очищенную неделю тренеров не назначено
        assertTrue(timetable.createCoachListFromTimetable().getCoachList().isEmpty(), "" +
                "Не должно быть тренеров на неделе");

        timetable.getCountByCoaches();

    }
}
