package be.howest.adria.application.pickupdrones;

import be.howest.adria.domain.ScheduleDate;
import be.howest.adria.domain.ScheduleFrequency;
import be.howest.adria.domain.TrashType;

import java.util.UUID;

public class UpdateScheduleItemByIdInput {
    public final UUID adriaId;
    public final UUID scheduleId;
    public final boolean disabled;


    public UpdateScheduleItemByIdInput(UUID adriaId, UUID scheduleId, boolean disabled) {
        this.adriaId = adriaId;
        this.scheduleId = scheduleId;
        this.disabled = disabled;
    }
}
