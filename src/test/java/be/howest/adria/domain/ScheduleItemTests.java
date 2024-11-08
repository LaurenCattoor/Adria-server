package be.howest.adria.domain;

import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ScheduleItemTests {

    @Test
    void testCreateScheduleItem(){
        UUID scheduleId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        TrashType trashType = TrashType.HOUSEHOLD;
        ScheduleFrequency frequency = ScheduleFrequency.WEEKLY;
        DayOfTheWeek dayOfTheWeek = DayOfTheWeek.MONDAY;
        ScheduleDate scheduleDate = new ScheduleDate(dayOfTheWeek, 10247);
        Date lastScheduleDate = new Date();

        ScheduleItem scheduleItem = ScheduleItem.create(scheduleId, accountId, trashType, frequency, scheduleDate, lastScheduleDate, false);
        ScheduleItem scheduleItem2 = ScheduleItem.create(trashType, frequency, scheduleDate, lastScheduleDate,false);

        assertNotNull(scheduleItem);
        assertNotNull(scheduleItem2);
    }

    @Test
    void testGetScheduleItemId() {
        UUID scheduleId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        TrashType trashType = TrashType.HOUSEHOLD;
        ScheduleFrequency frequency = ScheduleFrequency.WEEKLY;
        DayOfTheWeek dayOfTheWeek = DayOfTheWeek.MONDAY;
        ScheduleDate scheduleDate = new ScheduleDate(dayOfTheWeek, 10247);
        Date lastScheduleDate = new Date();

        ScheduleItem scheduleItem = ScheduleItem.create(scheduleId, accountId, trashType, frequency, scheduleDate, lastScheduleDate, false);

        assertEquals(scheduleId, scheduleItem.getScheduleId());
    }

    @Test
    void testGetAccountId() {
        UUID scheduleId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        TrashType trashType = TrashType.HOUSEHOLD;
        ScheduleFrequency frequency = ScheduleFrequency.WEEKLY;
        DayOfTheWeek dayOfTheWeek = DayOfTheWeek.MONDAY;
        ScheduleDate scheduleDate = new ScheduleDate(dayOfTheWeek, 10247);
        Date lastScheduleDate = new Date();

        ScheduleItem scheduleItem = ScheduleItem.create(scheduleId, accountId, trashType, frequency, scheduleDate, lastScheduleDate, false);

        assertEquals(accountId, scheduleItem.getAccountId());
    }

    @Test
    void testGetTrashType() {
        UUID scheduleId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        TrashType trashType = TrashType.HOUSEHOLD;
        ScheduleFrequency frequency = ScheduleFrequency.WEEKLY;
        DayOfTheWeek dayOfTheWeek = DayOfTheWeek.MONDAY;
        ScheduleDate scheduleDate = new ScheduleDate(dayOfTheWeek, 10247);
        Date lastScheduleDate = new Date();

        ScheduleItem scheduleItem = ScheduleItem.create(scheduleId, accountId, trashType, frequency, scheduleDate, lastScheduleDate, false);

        assertEquals(trashType, scheduleItem.getTrashType());
    }


    @Test
    void testGetFrequency() {
        UUID scheduleId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        TrashType trashType = TrashType.HOUSEHOLD;
        ScheduleFrequency frequency = ScheduleFrequency.WEEKLY;
        DayOfTheWeek dayOfTheWeek = DayOfTheWeek.MONDAY;
        ScheduleDate scheduleDate = new ScheduleDate(dayOfTheWeek, 10247);
        Date lastScheduleDate = new Date();

        ScheduleItem scheduleItem = ScheduleItem.create(scheduleId, accountId, trashType, frequency, scheduleDate, lastScheduleDate, false);

        assertEquals(frequency, scheduleItem.getFrequency());
    }

    @Test
    void testGetScheduleDate() {
        UUID scheduleId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        TrashType trashType = TrashType.HOUSEHOLD;
        ScheduleFrequency frequency = ScheduleFrequency.WEEKLY;
        DayOfTheWeek dayOfTheWeek = DayOfTheWeek.MONDAY;
        ScheduleDate scheduleDate = new ScheduleDate(dayOfTheWeek, 10247);
        Date lastScheduleDate = new Date();

        ScheduleItem scheduleItem = ScheduleItem.create(scheduleId, accountId, trashType, frequency, scheduleDate, lastScheduleDate, false);

        assertEquals(scheduleDate, scheduleItem.getScheduleDate());
    }

    @Test
    void testSetScheduleDate() {
        UUID scheduleId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        TrashType trashType = TrashType.HOUSEHOLD;
        ScheduleFrequency frequency = ScheduleFrequency.WEEKLY;
        DayOfTheWeek dayOfTheWeek = DayOfTheWeek.MONDAY;
        ScheduleDate scheduleDate = new ScheduleDate(dayOfTheWeek, 10247);
        Date lastScheduleDate = new Date();

        ScheduleItem scheduleItem = ScheduleItem.create(scheduleId, accountId, trashType, frequency, scheduleDate, lastScheduleDate, false);
        Date lateScheduleDate = new Date();
        scheduleItem.setLastScheduleDate(lateScheduleDate);

        assertEquals(lateScheduleDate, scheduleItem.getLastScheduleDate());
    }

    @Test
    void testIsDisabled() {
        UUID scheduleId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        TrashType trashType = TrashType.HOUSEHOLD;
        ScheduleFrequency frequency = ScheduleFrequency.WEEKLY;
        DayOfTheWeek dayOfTheWeek = DayOfTheWeek.MONDAY;
        ScheduleDate scheduleDate = new ScheduleDate(dayOfTheWeek, 10247);
        Date lastScheduleDate = new Date();

        ScheduleItem scheduleItem = ScheduleItem.create(scheduleId, accountId, trashType, frequency, scheduleDate, lastScheduleDate, false);

        assertFalse(scheduleItem.isDisabled());
    }

}
