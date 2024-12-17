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
    void testSetCondition() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 0f);

        drone.setCondition(75.5f);
        assertEquals(75.5f, drone.getCondition());
    }

    @Test
    void testAddWeight() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 0f);

        drone.addWeight(10.5f);
        assertEquals(10.5f, drone.getCurrentWeight());

        drone.addWeight(5.0f);
        assertEquals(15.5f, drone.getCurrentWeight());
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

        boolean equals = drone.equals(drone1);
        assertFalse(equals);
    }

    @Test
    void testEqualsWithSameObject() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 0f);

        boolean equals = drone.equals(drone);
        assertTrue(equals);
    }

    @Test
    void testEqualsWithNull() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 0f);

        boolean equals = drone.equals(null);
        assertFalse(equals);
    }

    @Test
    void testEqualsWithDifferentClass() {
        Object differentObject = new Object();
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 0f);

        boolean equals = drone.equals(differentObject);
        assertFalse(equals);
    }

    @Test
    void testEqualsWithDifferentMaxCapacity() {
        UUID droneId = UUID.randomUUID();
        Drone drone1 = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 0f);
        Drone drone2 = Drone.create(droneId, 0, 101, 100, DroneStatus.AVAILABLE, 0f);

        assertNotEquals(drone1, drone2);
    }

    @Test
    void testEqualsWithDifferentCurrentWeight() {
        UUID droneId = UUID.randomUUID();
        Drone drone1 = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 0f);
        Drone drone2 = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 1f);

        assertNotEquals(drone1, drone2);
    }

    @Test
    void testEqualsWithDifferentCondition() {
        UUID droneId = UUID.randomUUID();
        Drone drone1 = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 0f);
        Drone drone2 = Drone.create(droneId, 0, 100, 99, DroneStatus.AVAILABLE, 0f);

        assertNotEquals(drone1, drone2);
    }

    @Test
    void testEqualsWithDifferentDroneId() {
        UUID droneId1 = UUID.randomUUID();
        UUID droneId2 = UUID.randomUUID();
        Drone drone1 = Drone.create(droneId1, 0, 100, 100, DroneStatus.AVAILABLE, 0f);
        Drone drone2 = Drone.create(droneId2, 0, 100, 100, DroneStatus.AVAILABLE, 0f);

        assertNotEquals(drone1, drone2);
    }

    @Test
    void testEqualsWithDifferentAmountOfFlights() {
        UUID droneId = UUID.randomUUID();
        Drone drone1 = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 0f);
        Drone drone2 = Drone.create(droneId, 1, 100, 100, DroneStatus.AVAILABLE, 0f);

        assertNotEquals(drone1, drone2);
    }

    @Test
    void testEqualsWithDifferentCurrentLocation() {
        UUID droneId = UUID.randomUUID();
        Location location1 = new Location(24.9, 9.2, 0.5);
        Location location2 = new Location(25.0, 9.2, 0.5);
        Drone drone1 = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 0f);
        drone1.setCurrentLocation(location1);
        Drone drone2 = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 0f);
        drone2.setCurrentLocation(location2);

        assertNotEquals(drone1, drone2);
    }

    @Test
    void testEqualsWithDifferentStatus() {
        UUID droneId = UUID.randomUUID();
        Drone drone1 = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 0f);
        Drone drone2 = Drone.create(droneId, 0, 100, 100, DroneStatus.MAINTENANCE, 0f);

        assertNotEquals(drone1, drone2);
    }

    @Test
    void testHashCodeConsistency() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 0f);

        int initialHashCode = drone.hashCode();
        assertEquals(initialHashCode, drone.hashCode());
    }

    @Test
    void testDroneToString() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 0f);

        String expectedResult = String.format("Drone{droneId=%s, amountOfFlights=0, maxCapacity=100.0, currentWeight=0.0, currentLocation=null, status=AVAILABLE, condition=100.0}", droneId);
        String result = drone.toString();

        assertEquals(expectedResult, result);
    }
}