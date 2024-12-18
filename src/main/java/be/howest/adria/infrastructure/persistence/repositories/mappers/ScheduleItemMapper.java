package be.howest.adria.infrastructure.persistence.repositories.mappers;

import be.howest.adria.domain.*;
import be.howest.adria.domain.enums.DayOfTheWeek;
import be.howest.adria.domain.enums.ScheduleFrequency;
import be.howest.adria.domain.enums.TrashType;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.UUID;

public class ScheduleItemMapper implements ResultSetMapper<ScheduleItem> {
    private static final String SCHEDULE_ID = "schedule_item_id";
    private static final String TRASH_TYPE = "trash_type";
    private static final String FREQUENCY = "frequency";
    private static final String DAY = "day";
    private static final String TIME = "time";
    private static final String LAST_SCHEDULE_DATE = "last_scheduled_date";
    private static final String DISABLED = "disabled";
    private static final String ADRIA_ID = "adria_id";

    @Override
    public ScheduleItem map(ResultSet resultSet) throws SQLException {
        if (resultSet.getString(SCHEDULE_ID) == null) {
            return null;
        }

        UUID scheduleId = UUID.fromString(resultSet.getString(SCHEDULE_ID));
        UUID adriaId = UUID.fromString(resultSet.getString(ADRIA_ID));
        TrashType trashType = TrashType.fromString(resultSet.getString(TRASH_TYPE));
        ScheduleFrequency frequency = ScheduleFrequency.fromString(resultSet.getString(FREQUENCY));

        DayOfTheWeek day = DayOfTheWeek.fromString(resultSet.getString(DAY));
        long time = resultSet.getTimestamp(TIME).getTime();
        ScheduleDate scheduleDate = new ScheduleDate(day, time);

        Date lastScheduleDate = new Date(resultSet.getDate(LAST_SCHEDULE_DATE).getTime());
        boolean disabled = resultSet.getBoolean(DISABLED);
        return ScheduleItem.create(scheduleId, adriaId, trashType, frequency, scheduleDate, lastScheduleDate, disabled);
    }
}
