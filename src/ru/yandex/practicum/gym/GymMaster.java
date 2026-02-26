package ru.yandex.practicum.gym;

public class GymMaster {
    public static void main(String[] args) {

        Coach coach1 = new Coach("Иванов", "Иван", "Петрович");
        Coach coach2 = new Coach("Петрова", "Мария", "Сергеевна");
        Coach coach3 = new Coach("Сидоров", "Петр", null); // без отчества
        Coach coach4 = new Coach("Смирнова", "Анна", "Александровна");

        Group yogaAdult = new Group("Йога для взрослых", Age.ADULT, 60);
        Group yogaChild = new Group("Детская йога", Age.CHILD, 45);
        Group crossfit = new Group("CrossFit", Age.ADULT, 90);

        TimeOfDay t0900 = new TimeOfDay(9, 0);
        TimeOfDay t1100 = new TimeOfDay(11, 0);
        TimeOfDay t1800 = new TimeOfDay(18, 0);

        TrainingSession ts1 = new TrainingSession(yogaAdult, coach1, DayOfWeek.MONDAY, t0900);
        TrainingSession ts2 = new TrainingSession(crossfit, coach2, DayOfWeek.MONDAY, t1800);
        TrainingSession ts3 = new TrainingSession(yogaChild, coach3, DayOfWeek.TUESDAY, t1100);

        Timetable timetable = new Timetable();
        timetable.addNewTrainingSession(ts1);
        timetable.addNewTrainingSession(ts2);
        timetable.addNewTrainingSession(ts3);
        timetable.addNewTrainingSession(new TrainingSession(crossfit, coach3, DayOfWeek.MONDAY, t0900));

        System.out.println("=== Полное расписание ===");
        timetable.print();

        System.out.println("=== Расписание понедельника ===");
        timetable.printPerDay(DayOfWeek.MONDAY);

        System.out.println("=== Расписание по времени (Вторник 11:00) ===");
        timetable.printPerDayAndTime(DayOfWeek.TUESDAY, t1100);

        System.out.println("=== Список тренеров ===");
        timetable.getCountByCoaches();
    }
}