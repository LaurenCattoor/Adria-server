package be.howest.adria.domain;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ScheduleItemTests {
    @Test
    void testGetScheduleItemId() {
        UUID scheduleId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        TrashType trashType = TrashType.HOUSEHOLD;
        ScheduleFrequency frequency = ScheduleFrequency.WEEKLY;
        DayOfTheWeek dayOfTheWeek = DayOfTheWeek.MONDAY;
        ScheduleDate scheduleDate = new ScheduleDate(dayOfTheWeek, 10247);

        ScheduleItem scheduleItem = ScheduleItem.create(scheduleId, userId, trashType, frequency, scheduleDate);

        assertEquals(scheduleId, scheduleItem.getScheduleId());
    }

    @Test
    void testGetAccountId() {
        UUID scheduleId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        TrashType trashType = TrashType.HOUSEHOLD;
        ScheduleFrequency frequency = ScheduleFrequency.WEEKLY;
        DayOfTheWeek dayOfTheWeek = DayOfTheWeek.MONDAY;
        ScheduleDate scheduleDate = new ScheduleDate(dayOfTheWeek, 10247);

        ScheduleItem scheduleItem = ScheduleItem.create(scheduleId, userId, trashType, frequency, scheduleDate);

        assertEquals(userId, scheduleItem.getAccountId());
    }

    @Test
    void testGetTrashType() {
        UUID scheduleId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        TrashType trashType = TrashType.HOUSEHOLD;
        ScheduleFrequency frequency = ScheduleFrequency.WEEKLY;
        DayOfTheWeek dayOfTheWeek = DayOfTheWeek.MONDAY;
        ScheduleDate scheduleDate = new ScheduleDate(dayOfTheWeek, 10247);

        ScheduleItem scheduleItem = ScheduleItem.create(scheduleId, userId, trashType, frequency, scheduleDate);

        assertEquals(trashType, scheduleItem.getTrashType());
    }


    @Test
    void testGetFrequency() {
        UUID scheduleId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        TrashType trashType = TrashType.HOUSEHOLD;
        ScheduleFrequency frequency = ScheduleFrequency.WEEKLY;
        DayOfTheWeek dayOfTheWeek = DayOfTheWeek.MONDAY;
        ScheduleDate scheduleDate = new ScheduleDate(dayOfTheWeek, 10247);

        ScheduleItem scheduleItem = ScheduleItem.create(scheduleId, userId, trashType, frequency, scheduleDate);

        assertEquals(frequency, scheduleItem.getFrequency());
    }

    @Test
    void testGetScheduleDate() {
        UUID scheduleId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        TrashType trashType = TrashType.HOUSEHOLD;
        ScheduleFrequency frequency = ScheduleFrequency.WEEKLY;
        DayOfTheWeek dayOfTheWeek = DayOfTheWeek.MONDAY;
        ScheduleDate scheduleDate = new ScheduleDate(dayOfTheWeek, 10247);

        ScheduleItem scheduleItem = ScheduleItem.create(scheduleId, userId, trashType, frequency, scheduleDate);

        assertEquals(scheduleDate, scheduleItem.getScheduleDate());
    }

}
