package be.howest.adria.domain;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class DroneTests {

    @Test
    void testCreateDrone() {
        UUID droneId = UUID.randomUUID();

        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE);
        Drone drone2 = Drone.create(100, DroneStatus.AVAILABLE);

        assertNotNull(drone);
        assertNotNull(drone2);
    }

    @Test
    void testGetDroneId() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE);

        assertEquals(droneId, drone.getDroneId());
    }

    @Test
    void testGetAmountOfFlights() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE);

        assertEquals(0, drone.getAmountOfFlights());
    }

    @Test
    void testGetMaxCapacity() {
        UUID droneId = UUID.randomUUID();

        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE);

        assertEquals(100, drone.getMaxCapacity());
    }

    @Test
    void testGetCurrentLocation() {
        UUID droneId = UUID.randomUUID();
        Location currentLocation = new Location(24.9, 9.2, 0.5);
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE);
        drone.setCurrentLocation(currentLocation);

        assertEquals(currentLocation, drone.getCurrentLocation());
    }

    @Test
    void testGetDroneStatus() {
        UUID droneId = UUID.randomUUID();

        DroneStatus status = DroneStatus.DISABLED;
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE);
        drone.setDroneStatus(status);

        assertEquals(status, drone.getDroneStatus());
    }

    @Test
    void testSetCurrentLocation() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE);

        Location newLocation = new Location(25, 9.2, 0.5);
        drone.setCurrentLocation(newLocation);

        assertEquals(newLocation, drone.getCurrentLocation());
    }

    @Test
    void testSetDroneStatus() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE);

        DroneStatus newStatus = DroneStatus.MAINTENANCE;
        drone.setDroneStatus(newStatus);

        assertEquals(newStatus, drone.getDroneStatus());
    }

    @Test
    void testIncrementFlights() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE);

        drone.incrementFlights();
        drone.incrementFlights();

        assertEquals(2, drone.getAmountOfFlights());
    }

    @Test
    void testIsAvailableTrue() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE);

        assertTrue(drone.isAvailable());
    }

    @Test
    void testIsAvailableFalse() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.MAINTENANCE);

        assertFalse(drone.isAvailable());
    }

    @Test
    void testGetDroneCondition() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 56.16f, DroneStatus.AVAILABLE);

        assertEquals(56.16f, drone.getCondition());
    }
}
