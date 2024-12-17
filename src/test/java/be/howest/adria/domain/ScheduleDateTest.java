package be.howest.adria.domain;

import be.howest.adria.domain.enums.DayOfTheWeek;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScheduleDateTest {

    @Test
    void testEquals() {
        ScheduleDate date1 = new ScheduleDate(DayOfTheWeek.MONDAY, 1600L);
        ScheduleDate date2 = new ScheduleDate(DayOfTheWeek.MONDAY, 1600L);
        ScheduleDate date3 = new ScheduleDate(DayOfTheWeek.TUESDAY, 1600L);
        ScheduleDate date4 = new ScheduleDate(DayOfTheWeek.MONDAY, 1700L);
        ScheduleDate date5 = new ScheduleDate(DayOfTheWeek.MONDAY, 1600L);

        assertEquals(date1, date1);
        assertEquals(date1, date2);
        assertEquals(date2, date5);
        assertEquals(date1, date5);
        assertNotEquals(date1, date3);
        assertNotEquals(date1, date4);
        assertNotEquals(null, date1);
        assertNotEquals(new Object(), date1);
    }

    @Test
    void testHashCode() {
        ScheduleDate date1 = new ScheduleDate(DayOfTheWeek.MONDAY, 1600L);
        ScheduleDate date2 = new ScheduleDate(DayOfTheWeek.MONDAY, 1600L);
        ScheduleDate date3 = new ScheduleDate(DayOfTheWeek.TUESDAY, 1600L);
        ScheduleDate date4 = new ScheduleDate(DayOfTheWeek.MONDAY, 1700L);

        assertEquals(date1.hashCode(), date2.hashCode());
        assertNotEquals(date1.hashCode(), date3.hashCode());
        assertNotEquals(date1.hashCode(), date4.hashCode());
    }

    @Test
    void testScheduleDay() {
        ScheduleDate date = new ScheduleDate(DayOfTheWeek.FRIDAY, 1234L);
        assertEquals(DayOfTheWeek.FRIDAY, date.scheduleDay());
    }

    @Test
    void testScheduleTime() {
        ScheduleDate date = new ScheduleDate(DayOfTheWeek.FRIDAY, 1234L);
        assertEquals(1234L, date.scheduleTime());
    }

    @Test
    void testToString() {
        ScheduleDate date = new ScheduleDate(DayOfTheWeek.MONDAY, 1600L);
        String expected = "ScheduleDate{scheduleDay=MONDAY, scheduleTime=1600}";
        assertEquals(expected, date.toString());
    }
}