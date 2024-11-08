package be.howest.adria.application.pickupdrones;

import be.howest.adria.domain.ScheduleDate;
import be.howest.adria.domain.ScheduleFrequency;
import be.howest.adria.domain.TrashType;

import java.util.Date;
import java.util.UUID;

public class CreateScheduleItemInput {
    public final UUID scheduleId;
    public final UUID adriaId;
    public final TrashType trashType;
    public final ScheduleFrequency frequency;
    public final ScheduleDate scheduleDate;
    public final Date lastScheduleDate;
    public final boolean disabled;
    // adriaId, trashType, frequency, scheduleDate
    public CreateScheduleItemInput(UUID adriaId, TrashType trashType, ScheduleFrequency frequency, ScheduleDate scheduleDate) {
        this(UUID.randomUUID(), adriaId, trashType, frequency, scheduleDate, new Date(), false);
    }

    public CreateScheduleItemInput(UUID scheduleId,UUID adriaId, TrashType trashType, ScheduleFrequency frequency, ScheduleDate scheduleDate, Date lastScheduleDate, boolean disabled) {
        this.scheduleId = scheduleId;
        this.adriaId = adriaId;
        this.trashType = trashType;
        this.frequency = frequency;
        this.scheduleDate = scheduleDate;
        this.lastScheduleDate = lastScheduleDate;
        this.disabled = disabled;
    }
}
