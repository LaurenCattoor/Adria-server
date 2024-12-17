package be.howest.adria.domain;

import be.howest.adria.domain.enums.ScheduleFrequency;
import be.howest.adria.domain.enums.TrashType;

import java.util.Date;
import java.util.UUID;

public class ScheduleItem {
    private final UUID scheduleId;
    private final UUID accountId;
    private final TrashType trashType;
    private final ScheduleFrequency frequency;
    private final ScheduleDate scheduleDate;
    private Date lastScheduleDate;
    private boolean disabled;

    public static ScheduleItem create(
            TrashType trashType,
            ScheduleFrequency frequency,
            ScheduleDate scheduleDate,
            Date lastScheduleDate,
            boolean disabled
    ) {
        return create(UUID.randomUUID(), UUID.randomUUID(), trashType, frequency, scheduleDate, lastScheduleDate, disabled);
    }

    public static ScheduleItem create(
            UUID scheduleId,
            UUID accountId,
            TrashType trashType,
            ScheduleFrequency frequency,
            ScheduleDate scheduleDate,
            Date lastScheduleDate,
            boolean disabled
    ) {
        // Validation...
        return new ScheduleItem(scheduleId, accountId, trashType, frequency, scheduleDate, lastScheduleDate, disabled);
    }

    private ScheduleItem(UUID scheduleId, UUID accountId, TrashType trashType, ScheduleFrequency frequency, ScheduleDate scheduleDate, Date lastScheduleDate, boolean disabled) {
        this.scheduleId = scheduleId;
        this.accountId = accountId;
        this.frequency = frequency;
        this.scheduleDate = scheduleDate;
        this.trashType = trashType;
        this.lastScheduleDate = lastScheduleDate;
        this.disabled = disabled;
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

    public boolean isDisabled() {
        return disabled;
    }

    public void setDisabled(boolean disabled) {
        this.disabled = disabled;
    }

    @Override
    public String toString() {
        return "ScheduleItem{" +
                "scheduleId=" + scheduleId +
                ", accountId=" + accountId +
                ", trashType=" + trashType +
                ", frequency=" + frequency +
                ", scheduleDate=" + scheduleDate +
                ", lastScheduleDate=" + lastScheduleDate +
                ", disabled=" + disabled +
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

        ScheduleItem scheduleItem = (ScheduleItem) obj;
        return scheduleId.equals(scheduleItem.scheduleId);
    }

    @Override
    public int hashCode() {
        return scheduleId.hashCode();
    }
}
