package be.howest.adria.domain;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class DroneTests {

    @Test
    void testCreateDrone() {
        UUID droneId = UUID.randomUUID();
        Location currentLocation = new Location(24.9,9.2, 0.5);
        DroneStatus status = DroneStatus.AVAILABLE;

        Drone drone = Drone.create(droneId, 0, 100, currentLocation, status);
        Drone drone2 = Drone.create(100,currentLocation, status);

        assertNotNull(drone);
        assertNotNull(drone2);
    }

    @Test
    void testGetDroneId() {
        UUID droneId = UUID.randomUUID();
        Location currentLocation = new Location(24.9,9.2, 0.5);
        DroneStatus status = DroneStatus.AVAILABLE;
        Drone drone = Drone.create(droneId, 0, 100, currentLocation, status);

        assertEquals(droneId, drone.getDroneId());
    }

    @Test
    void testGetAmountOfFlights() {
        UUID droneId = UUID.randomUUID();
        Location currentLocation = new Location(24.9,9.2, 0.5);
        DroneStatus status = DroneStatus.AVAILABLE;
        Drone drone = Drone.create(droneId, 0, 100, currentLocation, status);

        assertEquals(0, drone.getAmountOfFlights());
    }

    @Test
    void testGetMaxCapacity() {
        UUID droneId = UUID.randomUUID();
        Location currentLocation = new Location(24.9,9.2, 0.5);
        DroneStatus status = DroneStatus.AVAILABLE;
        Drone drone = Drone.create(droneId, 0, 100, currentLocation, status);

        assertEquals(100, drone.getMaxCapacity());
    }

    @Test
    void testGetCurrentLocation() {
        UUID droneId = UUID.randomUUID();
        Location currentLocation = new Location(24.9,9.2, 0.5);
        DroneStatus status = DroneStatus.AVAILABLE;
        Drone drone = Drone.create(droneId, 0, 100, currentLocation, status);

        assertEquals(currentLocation, drone.getCurrentLocation());
    }

    @Test
    void testGetDroneStatus() {
        UUID droneId = UUID.randomUUID();
        Location currentLocation = new Location(24.9,9.2, 0.5);
        DroneStatus status = DroneStatus.AVAILABLE;
        Drone drone = Drone.create(droneId, 0, 100, currentLocation, status);

        assertEquals(status, drone.getDroneStatus());
    }

    @Test
    void testSetCurrentLocation() {
        UUID droneId = UUID.randomUUID();
        Location currentLocation = new Location(24.9,9.2, 0.5);
        DroneStatus status = DroneStatus.AVAILABLE;
        Drone drone = Drone.create(droneId, 0, 100, currentLocation, status);

        Location newLocation = new Location(25,9.2, 0.5);
        drone.setCurrentLocation(newLocation);

        assertEquals(newLocation, drone.getCurrentLocation());
    }

    @Test
    void testSetDroneStatus() {
        UUID droneId = UUID.randomUUID();
        Location currentLocation = new Location(24.9,9.2, 0.5);
        DroneStatus status = DroneStatus.AVAILABLE;
        Drone drone = Drone.create(droneId, 0, 100, currentLocation, status);

        DroneStatus newStatus = DroneStatus.MAINTENANCE;
        drone.setDroneStatus(newStatus);

        assertEquals(newStatus, drone.getDroneStatus());
    }

    @Test
    void testIncrementFlights() {
        UUID droneId = UUID.randomUUID();
        Location currentLocation = new Location(24.9,9.2, 0.5);
        DroneStatus status = DroneStatus.AVAILABLE;
        Drone drone = Drone.create(droneId, 0, 100, currentLocation, status);

        drone.incrementFlights();
        drone.incrementFlights();

        assertEquals(2, drone.getAmountOfFlights());
    }

    @Test
    void testIsAvailable() {
        UUID droneId = UUID.randomUUID();
        Location currentLocation = new Location(24.9,9.2, 0.5);
        DroneStatus status = DroneStatus.AVAILABLE;
        Drone drone = Drone.create(droneId, 0, 100, currentLocation, status);

        assertTrue(drone.isAvailable());
    }
}
