package be.howest.adria.infrastructure.persistence.repositories.mappers;

import be.howest.adria.domain.enums.DayOfTheWeek;
import be.howest.adria.domain.ScheduleDate;
import io.vertx.core.json.JsonObject;

public class ScheduleDateMapper {
    private ScheduleDateMapper() {
    }

    public static ScheduleDate fromJsonObj(JsonObject json) {
        return new ScheduleDate(
                DayOfTheWeek.fromString(json.getString("scheduleDay")),
                json.getLong("scheduleTime")
        );
    }
}
