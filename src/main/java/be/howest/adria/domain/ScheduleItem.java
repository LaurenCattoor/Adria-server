package be.howest.adria.domain;

import java.util.Date;
import java.util.UUID;

public class ScheduleItem {
    private final UUID scheduleId;
    private final UUID accountId;
    private final TrashType trashType;
    private final ScheduleFrequency frequency;
    private final ScheduleDate scheduleDate;
    private Date lastScheduleDate;

    public static ScheduleItem create(TrashType trashType, ScheduleFrequency frequency, ScheduleDate scheduleDate){
        return create(UUID.randomUUID(), UUID.randomUUID(), trashType, frequency, scheduleDate);
    }

    public static ScheduleItem create(UUID accountId, TrashType trashType, ScheduleFrequency frequency, ScheduleDate scheduleDate){
        return create(UUID.randomUUID(), accountId, trashType, frequency, scheduleDate);
    }

    public static ScheduleItem create(UUID scheduleId, UUID accountId, TrashType trashType, ScheduleFrequency frequency, ScheduleDate scheduleDate) {
        // Validation...
        return new ScheduleItem(scheduleId, accountId, trashType, frequency, scheduleDate);
    }

    private ScheduleItem(UUID scheduleId, UUID accountId, TrashType trashType, ScheduleFrequency frequency, ScheduleDate scheduleDate){
        this.scheduleId = scheduleId;
        this.accountId = accountId;
        this.frequency = frequency;
        this.scheduleDate = scheduleDate;
        this.trashType = trashType;
    }

    public UUID getScheduleId() {
        return scheduleId;
    }

    public UUID getAccountId() {
        return accountId;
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
