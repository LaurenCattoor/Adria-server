package be.howest.adria.domain;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DroneTests {

    @Test
    public void testGetDroneId() {
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 0, null, null);

        assertEquals(droneId, drone.getDroneId());
    }
}
