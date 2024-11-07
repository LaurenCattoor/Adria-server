package be.howest.adria.domain;

import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PickupTests {

    @Test
    public void testGetPickupId() {
        UUID pickupId = UUID.randomUUID();
        UUID droneId = UUID.randomUUID();
        Date pickupTime = new Date();
        Location pickupLocation = new Location(24.9,9.2, 0.5);
        PickupStatus pickupStatus = PickupStatus.SCHEDULED;
        TrashType trashType = TrashType.HOUSEHOLD;


        Pickup pickup = Pickup.create(pickupId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);

        assertEquals(pickupId, pickup.getPickupId());
    }

    @Test
    public void testGetDroneId() {
        UUID pickupId = UUID.randomUUID();
        UUID droneId = UUID.randomUUID();
        Date pickupTime = new Date();
        Location pickupLocation = new Location(24.9, 9.2, 0.5);
        PickupStatus pickupStatus = PickupStatus.SCHEDULED;
        TrashType trashType = TrashType.HOUSEHOLD;

        Pickup pickup = Pickup.create(pickupId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);

        assertEquals(droneId, pickup.getDroneId());
    }

    @Test
    public void testGetPickupTime() {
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
    public void testGetPickupLocation() {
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
    public void testGetStatus() {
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
    public void testGetTrashType() {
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
    public void testSetPickupStatus() {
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
    public void testSetPickupLocation() {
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
    public void testSetPickupTime() {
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

}
