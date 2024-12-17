package be.howest.adria.domain;

import be.howest.adria.domain.enums.DroneStatus;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class DroneTests {

    @Test
    void testCreateDrone() {
        UUID droneId = UUID.randomUUID();

        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 0f);
        Drone drone2 = Drone.create(100, DroneStatus.AVAILABLE);

        assertNotNull(drone);
        assertNotNull(drone2);
    }

    @Test
    void testGetDroneId() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 12.31f);

        assertEquals(droneId, drone.getDroneId());
    }

    @Test
    void testGetAmountOfFlights() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 21.13f);

        assertEquals(0, drone.getAmountOfFlights());
    }

    @Test
    void testGetMaxCapacity() {
        UUID droneId = UUID.randomUUID();

        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 12.6f);

        assertEquals(100, drone.getMaxCapacity());
    }

    @Test
    void testGetCurrentLocation() {
        UUID droneId = UUID.randomUUID();
        Location currentLocation = new Location(24.9, 9.2, 0.5);
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 4.12f);
        drone.setCurrentLocation(currentLocation);

        assertEquals(currentLocation, drone.getCurrentLocation());
    }

    @Test
    void testGetDroneStatus() {
        UUID droneId = UUID.randomUUID();

        DroneStatus status = DroneStatus.DISABLED;
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 0f);
        drone.setDroneStatus(status);

        assertEquals(status, drone.getDroneStatus());
    }

    @Test
    void testSetCurrentLocation() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 13.61f);

        Location newLocation = new Location(25, 9.2, 0.5);
        drone.setCurrentLocation(newLocation);

        assertEquals(newLocation, drone.getCurrentLocation());
    }

    @Test
    void testSetDroneStatus() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 12.1f);

        DroneStatus newStatus = DroneStatus.MAINTENANCE;
        drone.setDroneStatus(newStatus);

        assertEquals(newStatus, drone.getDroneStatus());
    }

    @Test
    void testIncrementFlights() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 0f);

        drone.incrementFlights();
        drone.incrementFlights();

        assertEquals(2, drone.getAmountOfFlights());
    }

    @Test
    void testIsAvailableTrue() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 19.83f);

        assertTrue(drone.isAvailable());
    }

    @Test
    void testIsAvailableFalse() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.MAINTENANCE, 0f);

        assertFalse(drone.isAvailable());
    }

    @Test
    void testGetDroneCondition() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 56.16f, DroneStatus.AVAILABLE, 15.21f);

        assertEquals(56.16f, drone.getCondition());
    }

    @Test
    void testDroneEquality_success(){
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 0f);
        Drone drone1 = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 0f);

        assertEquals(drone, drone1);
    }

    @Test
    void testDroneEquality_failure(){
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 0f);
        Drone drone1 = Drone.create(100, DroneStatus.AVAILABLE);

        assertNotEquals(drone, drone1);
    }
}
