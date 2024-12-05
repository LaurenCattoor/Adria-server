package be.howest.adria.domain;

public enum DayOfTheWeek {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY;

    public static DayOfTheWeek fromString(String dayOfTheWeek) {
        return DayOfTheWeek.valueOf(dayOfTheWeek.toUpperCase());
    }
}
