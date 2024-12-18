package be.howest.adria.domain;

import be.howest.adria.domain.enums.DayOfTheWeek;
import be.howest.adria.domain.enums.ScheduleFrequency;
import be.howest.adria.domain.enums.TrashType;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ScheduleItemTests {

    @Test
    void testCreateScheduleItem() {
        UUID scheduleId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        TrashType trashType = TrashType.HOUSEHOLD;
        ScheduleFrequency frequency = ScheduleFrequency.WEEKLY;
        DayOfTheWeek dayOfTheWeek = DayOfTheWeek.MONDAY;
        ScheduleDate scheduleDate = new ScheduleDate(dayOfTheWeek, 10247);
        Date lastScheduleDate = new Date();

        ScheduleItem scheduleItem = ScheduleItem.create(scheduleId, accountId, trashType, frequency, scheduleDate, lastScheduleDate, false);
        ScheduleItem scheduleItem2 = ScheduleItem.create(trashType, frequency, scheduleDate, lastScheduleDate, false);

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

    @Test
    void testScheduleItemEquality_success() {
        // Arrange
        UUID scheduleId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        TrashType trashType = TrashType.HOUSEHOLD;
        ScheduleFrequency frequency = ScheduleFrequency.WEEKLY;
        DayOfTheWeek dayOfTheWeek = DayOfTheWeek.MONDAY;
        ScheduleDate scheduleDate = new ScheduleDate(dayOfTheWeek, 10247);
        Date lastScheduleDate = new Date();
        ScheduleItem scheduleItem1 = ScheduleItem.create(scheduleId, accountId, trashType, frequency, scheduleDate, lastScheduleDate, false);
        ScheduleItem scheduleItem2 = ScheduleItem.create(scheduleId, accountId, trashType, frequency, scheduleDate, lastScheduleDate, false);

        // Act
        boolean result = scheduleItem1.equals(scheduleItem2);

        // Assert
        assertTrue(result);
    }

    @Test
    void testScheduleItemEquality_failure() {
        // Arrange
        UUID scheduleId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        TrashType trashType = TrashType.HOUSEHOLD;
        ScheduleFrequency frequency = ScheduleFrequency.WEEKLY;
        DayOfTheWeek dayOfTheWeek = DayOfTheWeek.MONDAY;
        ScheduleDate scheduleDate = new ScheduleDate(dayOfTheWeek, 10247);
        Date lastScheduleDate = new Date();
        ScheduleItem scheduleItem1 = ScheduleItem.create(scheduleId, accountId, trashType, frequency, scheduleDate, lastScheduleDate, false);
        ScheduleItem scheduleItem2 = ScheduleItem.create(UUID.randomUUID(), accountId, trashType, frequency, scheduleDate, lastScheduleDate, false);

        // Act
        boolean result = scheduleItem1.equals(scheduleItem2);

        // Assert
        assertFalse(result);
    }

    @Test
    void testScheduleItemEquality_differentObjects() {
        // Arrange
        UUID scheduleId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        TrashType trashType = TrashType.HOUSEHOLD;
        ScheduleFrequency frequency = ScheduleFrequency.WEEKLY;
        DayOfTheWeek dayOfTheWeek = DayOfTheWeek.MONDAY;
        ScheduleDate scheduleDate = new ScheduleDate(dayOfTheWeek, 10247);
        Date lastScheduleDate = new Date();
        ScheduleItem scheduleItem = ScheduleItem.create(scheduleId, accountId, trashType, frequency, scheduleDate, lastScheduleDate, false);

        // Act
        boolean result = scheduleItem.equals(new Object());

        // Assert
        assertFalse(result);
    }

    @Test
    void testScheduleItemEquality_nullObject() {
        // Arrange
        UUID scheduleId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        TrashType trashType = TrashType.HOUSEHOLD;
        ScheduleFrequency frequency = ScheduleFrequency.WEEKLY;
        DayOfTheWeek dayOfTheWeek = DayOfTheWeek.MONDAY;
        ScheduleDate scheduleDate = new ScheduleDate(dayOfTheWeek, 10247);
        Date lastScheduleDate = new Date();
        ScheduleItem scheduleItem = ScheduleItem.create(scheduleId, accountId, trashType, frequency, scheduleDate, lastScheduleDate, false);

        // Act
        boolean result = scheduleItem.equals(null);

        // Assert
        assertFalse(result);
    }

    @Test
    void testScheduleItemEquality_sameObject() {
        // Arrange
        UUID scheduleId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        TrashType trashType = TrashType.HOUSEHOLD;
        ScheduleFrequency frequency = ScheduleFrequency.WEEKLY;
        DayOfTheWeek dayOfTheWeek = DayOfTheWeek.MONDAY;
        ScheduleDate scheduleDate = new ScheduleDate(dayOfTheWeek, 10247);
        Date lastScheduleDate = new Date();
        ScheduleItem scheduleItem = ScheduleItem.create(scheduleId, accountId, trashType, frequency, scheduleDate, lastScheduleDate, false);

        // Act
        boolean result = scheduleItem.equals(scheduleItem);

        // Assert
        assertTrue(result);
    }

    @Test
    void testScheduleItemToString() {
        // Arrange
        UUID scheduleId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        TrashType trashType = TrashType.HOUSEHOLD;
        ScheduleFrequency frequency = ScheduleFrequency.WEEKLY;
        DayOfTheWeek dayOfTheWeek = DayOfTheWeek.MONDAY;
        ScheduleDate scheduleDate = new ScheduleDate(dayOfTheWeek, 10247);
        Date lastScheduleDate = new Date();
        boolean disabled = false;

        ScheduleItem scheduleItem = ScheduleItem.create(scheduleId, accountId, trashType, frequency, scheduleDate, lastScheduleDate, disabled);

        // Act
        String result = scheduleItem.toString();

        // Assert
        String expected = "ScheduleItem{" +
                "scheduleId=" + scheduleId +
                ", accountId=" + accountId +
                ", trashType=" + trashType +
                ", frequency=" + frequency +
                ", scheduleDate=" + scheduleDate +
                ", lastScheduleDate=" + lastScheduleDate +
                ", disabled=" + disabled +
                '}';
        assertEquals(expected, result);
    }

    @Test
    void testScheduleItemHashCode() {
        // Arrange
        UUID scheduleId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        TrashType trashType = TrashType.HOUSEHOLD;
        ScheduleFrequency frequency = ScheduleFrequency.WEEKLY;
        DayOfTheWeek dayOfTheWeek = DayOfTheWeek.MONDAY;
        ScheduleDate scheduleDate = new ScheduleDate(dayOfTheWeek, 10247);
        Date lastScheduleDate = new Date();
        boolean disabled = false;

        ScheduleItem scheduleItem = ScheduleItem.create(scheduleId, accountId, trashType, frequency, scheduleDate, lastScheduleDate, disabled);

        // Act
        int initialHashCode = scheduleItem.hashCode();
        int secondHashCode = scheduleItem.hashCode();

        // Assert
        assertEquals(initialHashCode, secondHashCode);
    }
}
