package be.howest.adria.application;

import be.howest.adria.application.shared.MockDroneRepository;
import be.howest.adria.domain.Drone;
import be.howest.adria.domain.DroneStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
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
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 35.1f);

        // Act
        mockDroneRepository.save(drone);

        // Assert
        assertTrue(mockDroneRepository.byId(droneId).isPresent());
    }

    @Test
    void testFindDroneById() {
        // Arrange
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 51.f);
        mockDroneRepository.save(drone);

        // Act
        Drone foundDrone = mockDroneRepository.byId(droneId).orElse(null);

        // Assert
        assertNotNull(foundDrone);
        assertEquals(droneId, foundDrone.getDroneId());
    }

    @Test
    void testDronesByStatus() {
        // Arrange
        UUID droneId1 = UUID.randomUUID();
        UUID droneId2 = UUID.randomUUID();
        Drone drone1 = Drone.create(droneId1, 0, 100, 100, DroneStatus.AVAILABLE, 0f);
        Drone drone2 = Drone.create(droneId2, 0, 100, 100, DroneStatus.AVAILABLE, 14.41f);
        Drone drone3 = Drone.create(droneId2, 0, 100, 100, DroneStatus.BUSY, 16.71f);
        mockDroneRepository.save(drone1);
        mockDroneRepository.save(drone2);
        mockDroneRepository.save(drone3);

        // Act
        List<Drone> dronesByStatus = mockDroneRepository.byStatus(DroneStatus.AVAILABLE);

        // Assert
        assertEquals(2, dronesByStatus.size());
    }

    @Test
    void testDeleteDrone() {
        // Arrange
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 0, 100, 100, DroneStatus.AVAILABLE, 13.17f);
        mockDroneRepository.save(drone);

        // Act
        mockDroneRepository.remove(drone);

        // Assert
        assertFalse(mockDroneRepository.byId(droneId).isPresent());
    }
}