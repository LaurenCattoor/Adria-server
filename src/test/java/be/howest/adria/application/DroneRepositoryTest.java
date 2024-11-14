package be.howest.adria.application;

import be.howest.adria.application.shared.MockDroneRepository;
import be.howest.adria.domain.Drone;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class DroneRepositoryTest {
    private MockDroneRepository mockDroneRepository;

    @BeforeEach
    void setUp() {
        mockDroneRepository = new MockDroneRepository();
    }

    @Test
    void testSaveDrone() {
        // Arrange
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100);

        // Act
        mockDroneRepository.save(drone);

        // Assert
        assertTrue(mockDroneRepository.byId(droneId).isPresent());
    }

    @Test
    void testFindDroneById() {
        // Arrange
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100);
        mockDroneRepository.save(drone);

        // Act
        Drone foundDrone = mockDroneRepository.byId(droneId).orElse(null);

        // Assert
        assertNotNull(foundDrone);
        assertEquals(droneId, foundDrone.getDroneId());
    }

    @Test
    void testDeleteDrone() {
        // Arrange
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100);
        mockDroneRepository.save(drone);

        // Act
        mockDroneRepository.remove(drone);

        // Assert
        assertFalse(mockDroneRepository.byId(droneId).isPresent());
    }
}