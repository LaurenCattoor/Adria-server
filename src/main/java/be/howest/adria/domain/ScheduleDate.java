package be.howest.adria.domain;


import be.howest.adria.domain.enums.DayOfTheWeek;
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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        ScheduleDate scheduleDate = (ScheduleDate) obj;
        return scheduleDay.equals(scheduleDate.scheduleDay) &&
                scheduleTime == scheduleDate.scheduleTime;
    }

    @Override
    public int hashCode() {
        return scheduleDay.hashCode() + Long.hashCode(scheduleTime);
    }
}
