package be.howest.adria.application;

import be.howest.adria.application.pickupdrones.GetDroneLocation;
import be.howest.adria.application.pickupdrones.GetDroneLocationInput;
import be.howest.adria.application.pickupdrones.UpdateDroneLocation;
import be.howest.adria.application.pickupdrones.UpdateDroneLocationInput;
import be.howest.adria.application.shared.MockDroneRepository;
import be.howest.adria.application.shared.MockGetDroneLocationOutputPort;
import be.howest.adria.domain.Drone;
import be.howest.adria.domain.DroneStatus;
import be.howest.adria.domain.Location;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DroneUseCasesTest {
    private MockDroneRepository mockDroneRepository;
    private UpdateDroneLocation updateDroneLocationUseCase;
    private GetDroneLocation getDroneLocationUseCase;

    @BeforeEach
    void setUp() {
        mockDroneRepository = new MockDroneRepository();
        updateDroneLocationUseCase = new UpdateDroneLocation(mockDroneRepository);
        getDroneLocationUseCase = new GetDroneLocation(mockDroneRepository, new MockGetDroneLocationOutputPort());
    }

    @Test
    void testUpdateDroneLocation() {
        // Arrange
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 1, 100f, 100, DroneStatus.AVAILABLE);
        mockDroneRepository.save(drone);
        UpdateDroneLocationInput input = new UpdateDroneLocationInput(droneId, 51.2194475, 3.2246997, 41.231, DroneStatus.AVAILABLE);

        // Act
        updateDroneLocationUseCase.execute(input);

        // Assert
        assertEquals(51.2194475, mockDroneRepository.byId(droneId).orElseThrow().getCurrentLocation().latitude());
    }

    @Test
    void testUpdateDroneStatus() {
        // Arrange
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 71, 50f, 100, DroneStatus.AVAILABLE);
        mockDroneRepository.save(drone);
        UpdateDroneLocationInput input = new UpdateDroneLocationInput(droneId, 11.531, 6.2516, 18.631, DroneStatus.MAINTENANCE);

        // Act
        updateDroneLocationUseCase.execute(input);

        // Assert
        assertEquals(DroneStatus.MAINTENANCE, mockDroneRepository.byId(droneId).orElseThrow().getDroneStatus());
    }

    @Test
    void testGetDroneLocation() {
        // Arrange
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 71, 50f, 100, DroneStatus.BUSY);
        Location location = new Location(51.2194475, 3.2246997, 41.231);
        drone.setCurrentLocation(location);
        mockDroneRepository.save(drone);

        GetDroneLocationInput input = new GetDroneLocationInput(
                drone.getDroneId(),
                UUID.randomUUID()
        );

        // Act
        getDroneLocationUseCase.execute(input);

        // Assert
        assertEquals(location, mockDroneRepository.byId(droneId).orElseThrow().getCurrentLocation());
    }
}