package be.howest.adria.domain;

import be.howest.adria.domain.enums.PickupStatus;
import be.howest.adria.domain.enums.TrashType;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class PickupTests {

    @Test
    void testCreatePickup() {
        UUID pickupId = UUID.randomUUID();
        UUID droneId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        Date pickupTime = new Date();
        Location pickupLocation = new Location(24.9,9.2, 0.5);
        PickupStatus pickupStatus = PickupStatus.SCHEDULED;
        TrashType trashType = TrashType.HOUSEHOLD;

        Pickup pickup = Pickup.create(pickupId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);
        Pickup pickup1 = Pickup.create(pickupId, accountId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);

        assertNotNull(pickup);
        assertNotNull(pickup1);
    }

    @Test
    void testGetPickupId() {
        UUID pickupId = UUID.randomUUID();
        UUID droneId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        Date pickupTime = new Date();
        Location pickupLocation = new Location(24.9,9.2, 0.5);
        PickupStatus pickupStatus = PickupStatus.SCHEDULED;
        TrashType trashType = TrashType.HOUSEHOLD;


        Pickup pickup = Pickup.create(pickupId, accountId, droneId, pickupTime, pickupLocation, pickupStatus,trashType);

        assertEquals(pickupId, pickup.getPickupId());
    }

    @Test
    void testGetAccountId() {
        UUID pickupId = UUID.randomUUID();
        UUID droneId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        Date pickupTime = new Date();
        Location pickupLocation = new Location(24.9,9.2, 0.5);
        PickupStatus pickupStatus = PickupStatus.SCHEDULED;
        TrashType trashType = TrashType.HOUSEHOLD;

        Pickup pickup = Pickup.create(pickupId, accountId, droneId, pickupTime, pickupLocation, pickupStatus,trashType);

        assertEquals(accountId, pickup.getAccountId());
    }

    @Test
    void testGetDroneId() {
        UUID pickupId = UUID.randomUUID();
        UUID droneId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        Date pickupTime = new Date();
        Location pickupLocation = new Location(24.9, 9.2, 0.5);
        PickupStatus pickupStatus = PickupStatus.SCHEDULED;
        TrashType trashType = TrashType.HOUSEHOLD;

        Pickup pickup = Pickup.create(pickupId, accountId, droneId, pickupTime, pickupLocation, pickupStatus,trashType);

        assertEquals(droneId, pickup.getDroneId());
    }

    @Test
    void testGetPickupTime() {
        UUID pickupId = UUID.randomUUID();
        UUID droneId = UUID.randomUUID();
        Date pickupTime = new Date();
        Location pickupLocation = new Location(24.9, 9.2, 0.5);
        PickupStatus pickupStatus = PickupStatus.SCHEDULED;
        TrashType trashType = TrashType.HOUSEHOLD;

        Pickup pickup = Pickup.create(pickupId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);

        assertEquals(pickupTime, pickup.getPickupTime());
    }

    @Test
    void testGetPickupLocation() {
        UUID pickupId = UUID.randomUUID();
        UUID droneId = UUID.randomUUID();
        Date pickupTime = new Date();
        Location pickupLocation = new Location(24.9, 9.2, 0.5);
        PickupStatus pickupStatus = PickupStatus.SCHEDULED;
        TrashType trashType = TrashType.HOUSEHOLD;

        Pickup pickup = Pickup.create(pickupId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);

        assertEquals(pickupLocation, pickup.getPickupLocation());
    }

    @Test
    void testGetStatus() {
        UUID pickupId = UUID.randomUUID();
        UUID droneId = UUID.randomUUID();
        Date pickupTime = new Date();
        Location pickupLocation = new Location(24.9, 9.2, 0.5);
        PickupStatus pickupStatus = PickupStatus.SCHEDULED;
        TrashType trashType = TrashType.HOUSEHOLD;

        Pickup pickup = Pickup.create(pickupId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);

        assertEquals(pickupStatus, pickup.getStatus());
    }

    @Test
    void testGetTrashType() {
        UUID pickupId = UUID.randomUUID();
        UUID droneId = UUID.randomUUID();
        Date pickupTime = new Date();
        Location pickupLocation = new Location(24.9, 9.2, 0.5);
        PickupStatus pickupStatus = PickupStatus.SCHEDULED;
        TrashType trashType = TrashType.HOUSEHOLD;

        Pickup pickup = Pickup.create(pickupId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);

        assertEquals(trashType, pickup.getTrashType());
    }

    @Test
    void testSetPickupStatus() {
        UUID pickupId = UUID.randomUUID();
        UUID droneId = UUID.randomUUID();
        Date pickupTime = new Date();
        Location pickupLocation = new Location(24.9, 9.2, 0.5);
        PickupStatus pickupStatus = PickupStatus.SCHEDULED;
        TrashType trashType = TrashType.HOUSEHOLD;

        Pickup pickup = Pickup.create(pickupId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);
        pickup.setPickupStatus(PickupStatus.COMPLETED);

        assertEquals(PickupStatus.COMPLETED, pickup.getStatus());
    }

    @Test
    void testSetPickupLocation() {
        UUID pickupId = UUID.randomUUID();
        UUID droneId = UUID.randomUUID();
        Date pickupTime = new Date();
        Location pickupLocation = new Location(24.9, 9.2, 0.5);
        PickupStatus pickupStatus = PickupStatus.SCHEDULED;
        TrashType trashType = TrashType.HOUSEHOLD;

        Pickup pickup = Pickup.create(pickupId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);
        Location newLocation = new Location(26, 9.2, 0.5);
        pickup.setPickupLocation(newLocation);

        assertEquals(newLocation, pickup.getPickupLocation());
    }

    @Test
    void testSetPickupTime() {
        UUID pickupId = UUID.randomUUID();
        UUID droneId = UUID.randomUUID();
        Date pickupTime = new Date();
        Location pickupLocation = new Location(24.9, 9.2, 0.5);
        PickupStatus pickupStatus = PickupStatus.SCHEDULED;
        TrashType trashType = TrashType.HOUSEHOLD;

        Pickup pickup = Pickup.create(pickupId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);
        Date newPickupTime = new Date();
        pickup.setPickupTime(newPickupTime);

        assertEquals(newPickupTime, pickup.getPickupTime());
    }

    @Test
    void testPickupEquality_success() {
        UUID pickupId = UUID.randomUUID();
        UUID droneId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        Date pickupTime = new Date();
        Location pickupLocation = new Location(24.9, 9.2, 0.5);
        PickupStatus pickupStatus = PickupStatus.SCHEDULED;
        TrashType trashType = TrashType.HOUSEHOLD;

        Pickup pickup1 = Pickup.create(pickupId, accountId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);
        Pickup pickup2 = Pickup.create(pickupId, accountId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);

        boolean result = pickup1.equals(pickup2);

        assertTrue(result);
    }

    @Test
    void testPickupEquality_failure() {
        UUID pickupId = UUID.randomUUID();
        UUID droneId = UUID.randomUUID();
        Date pickupTime = new Date();
        Location pickupLocation = new Location(24.9, 9.2, 0.5);
        PickupStatus pickupStatus = PickupStatus.SCHEDULED;
        TrashType trashType = TrashType.HOUSEHOLD;

        Pickup pickup1 = Pickup.create(pickupId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);
        Pickup pickup2 = Pickup.create(UUID.randomUUID(), droneId, pickupTime, pickupLocation, pickupStatus, trashType);

        boolean result = pickup1.equals(pickup2);

        assertFalse(result);
    }

    @Test
    void testEqualsWithSameClassDifferentInstance() {
        UUID pickupId1 = UUID.randomUUID();
        UUID pickupId2 = UUID.randomUUID();
        UUID droneId = UUID.randomUUID();
        Date pickupTime = new Date();
        Location pickupLocation = new Location(24.9, 9.2, 0.5);
        PickupStatus pickupStatus = PickupStatus.SCHEDULED;
        TrashType trashType = TrashType.HOUSEHOLD;

        Pickup pickup1 = Pickup.create(pickupId1, UUID.randomUUID(), droneId, pickupTime, pickupLocation, pickupStatus, trashType);
        Pickup pickup2 = Pickup.create(pickupId2, UUID.randomUUID(), droneId, pickupTime, pickupLocation, pickupStatus, trashType);

        assertNotEquals(pickup1, pickup2);
    }

    @Test
    void testEqualsWithSameObject() {
        UUID pickupId = UUID.randomUUID();
        UUID droneId = UUID.randomUUID();
        Date pickupTime = new Date();
        Location pickupLocation = new Location(24.9, 9.2, 0.5);
        PickupStatus pickupStatus = PickupStatus.SCHEDULED;
        TrashType trashType = TrashType.HOUSEHOLD;

        Pickup pickup = Pickup.create(pickupId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);

        assertEquals(pickup, pickup);
    }

    @Test
    void testEqualsWithNull() {
        // Provide null to Pickup
        UUID pickupId = UUID.randomUUID();
        UUID droneId = UUID.randomUUID();
        Date pickupTime = new Date();
        Location pickupLocation = new Location(24.9, 9.2, 0.5);
        PickupStatus pickupStatus = PickupStatus.SCHEDULED;
        TrashType trashType = TrashType.HOUSEHOLD;

        Pickup pickup = Pickup.create(pickupId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);

        boolean equals = pickup.equals(null);
        assertFalse(equals);
    }

    @Test
    void testEqualsWithDifferentClass() {
        UUID pickupId = UUID.randomUUID();
        UUID droneId = UUID.randomUUID();
        Date pickupTime = new Date();
        Location pickupLocation = new Location(24.9, 9.2, 0.5);
        PickupStatus pickupStatus = PickupStatus.SCHEDULED;
        TrashType trashType = TrashType.HOUSEHOLD;

        Pickup pickup = Pickup.create(pickupId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);

        boolean equals = pickup.equals(new Object());
        assertFalse(equals);
    }

    @Test
    void testHashCodeConsistency() {
        UUID pickupId = UUID.randomUUID();
        UUID droneId = UUID.randomUUID();
        Date pickupTime = new Date();
        Location pickupLocation = new Location(24.9, 9.2, 0.5);
        PickupStatus pickupStatus = PickupStatus.SCHEDULED;
        TrashType trashType = TrashType.HOUSEHOLD;

        Pickup pickup = Pickup.create(pickupId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);

        int initialHashCode = pickup.hashCode();
        assertEquals(initialHashCode, pickup.hashCode());
    }

    @Test
    void testPickupToString() {
        // Arrange
        UUID pickupId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        UUID droneId = UUID.randomUUID();
        Date pickupTime = new Date();
        Location pickupLocation = new Location(51.2194475, 3.2246997, 41.231);
        PickupStatus pickupStatus = PickupStatus.SCHEDULED;
        TrashType trashType = TrashType.HOUSEHOLD;

        Pickup pickup = Pickup.create(pickupId, accountId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);

        // Act
        String result = pickup.toString();

        // Assert
        String expected = "Pickup{" +
                "pickupId=" + pickupId +
                ", accountId=" + accountId +
                ", droneId=" + droneId +
                ", pickupTime=" + pickupTime +
                ", pickupLocation=" + pickupLocation +
                ", pickupStatus=" + pickupStatus +
                ", trashType=" + trashType +
                '}';
        assertEquals(expected, result);
    }
}
