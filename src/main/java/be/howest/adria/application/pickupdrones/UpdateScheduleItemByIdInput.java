package be.howest.adria.application.pickupdrones;

import be.howest.adria.domain.ScheduleDate;
import be.howest.adria.domain.ScheduleFrequency;
import be.howest.adria.domain.TrashType;

import java.util.UUID;

public class UpdateScheduleItemByIdInput {
    public final UUID adriaId;
    public final UUID scheduleId;
    public final TrashType trashType;
    public final ScheduleFrequency frequency;
    public final ScheduleDate scheduleDate;


    public UpdateScheduleItemByIdInput(UUID adriaId, UUID scheduleId, TrashType trashType, ScheduleFrequency frequency, ScheduleDate scheduleDate) {
        this.adriaId = adriaId;
        this.scheduleId = scheduleId;
        this.trashType = trashType;
        this.frequency = frequency;
        this.scheduleDate = scheduleDate;
    }
}
