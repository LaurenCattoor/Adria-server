package be.howest.adria.domain;

import be.howest.adria.domain.enums.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EnumTests {
    @Test
    void testDayOfTheWeekFromString() {
        DayOfTheWeek day = DayOfTheWeek.fromString("monday");
        assertEquals(DayOfTheWeek.MONDAY, day);
    }

    @Test
    void testDroneStatusFromString() {
        DroneStatus status = DroneStatus.fromString("available");
        assertEquals(DroneStatus.AVAILABLE, status);
    }

    @Test
    void testPickupStatusFromString() {
        PickupStatus status = PickupStatus.fromString("scheduled");
        assertEquals(PickupStatus.SCHEDULED, status);
    }

    @Test
    void testScheduleFrequencyFromString() {
        ScheduleFrequency frequency = ScheduleFrequency.fromString("once");
        assertEquals(ScheduleFrequency.ONCE, frequency);
    }

    @Test
    void testTrashTypeFromString() {
        TrashType trashType = TrashType.fromString("recyclable");
        assertEquals(TrashType.RECYCLABLE, trashType);
    }
}
