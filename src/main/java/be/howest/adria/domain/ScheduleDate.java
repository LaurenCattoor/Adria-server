package be.howest.adria.domain;


import io.vertx.core.json.JsonObject;

public record ScheduleDate(DayOfTheWeek scheduleDay, long scheduleTime) {

    public static ScheduleDate fromJsonObj(JsonObject json) {
        return new ScheduleDate(
                DayOfTheWeek.fromString(json.getString("scheduleDay")),
                json.getLong("scheduleTime")
        );
    }

    @Override
    public String toString() {
        return "ScheduleDate{" +
                "scheduleDay=" + scheduleDay +
                ", scheduleTime=" + scheduleTime +
                '}';
    }
}
