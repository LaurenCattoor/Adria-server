package be.howest.adria.domain;

public enum ScheduleFrequency {
    ONCE,
    WEEKLY,
    BI_WEEKLY,
    TRI_WEEKLY,
    MONTHLY;

    public static ScheduleFrequency fromString(String frequency) {
        return ScheduleFrequency.valueOf(frequency.toUpperCase());
    }
}
