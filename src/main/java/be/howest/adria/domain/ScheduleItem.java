package be.howest.adria.domain;

import java.util.Date;
import java.util.UUID;

public class ScheduleItem {
    private final UUID scheduleId;
    private final UUID userId;
    private final TrashType trashType;
    private final ScheduleFrequency frequency;
    private final ScheduleDate scheduleDate;
    private Date lastScheduleDate;

    public ScheduleItem(TrashType trashType, ScheduleFrequency frequency, ScheduleDate scheduleDate){
        this(UUID.randomUUID(), UUID.randomUUID(), trashType, frequency, scheduleDate);
    }

    public ScheduleItem(UUID scheduleId, UUID userId, TrashType trashType, ScheduleFrequency frequency, ScheduleDate scheduleDate){
        this.scheduleId = scheduleId;
        this.userId = userId;
        this.frequency = frequency;
        this.scheduleDate = scheduleDate;
        this.trashType = trashType;
    }

    public UUID getScheduleId() {
        return scheduleId;
    }

    public UUID getUserId() {
        return userId;
    }

    public TrashType getTrashType() {
        return trashType;
    }

    public ScheduleFrequency getFrequency() {
        return frequency;
    }

    public ScheduleDate getScheduleDate() {
        return scheduleDate;
    }

    public Date getLastScheduleDate() {
        return lastScheduleDate;
    }

    public void setLastScheduleDate(Date lastScheduleDate) {
        this.lastScheduleDate = lastScheduleDate;
    }
}
