package be.howest.adria.application;

import be.howest.adria.application.pickupdrones.*;
import be.howest.adria.domain.Drone;
import be.howest.adria.domain.enums.DroneStatus;
import be.howest.adria.domain.Location;
import be.howest.adria.shared.MockDroneRepository;
import be.howest.adria.shared.outputs.MockGetDroneLocationOutputPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DroneOperationsTests {
    private MockDroneRepository mockDroneRepository;
    private UpdateDroneLocation updateDroneLocationUseCase;
    private GetDroneLocation getDroneLocationUseCase;
    private SendCollectedPickupData sendCollectedPickupDataUseCase;

    @BeforeEach
    void setUp() {
        mockDroneRepository = new MockDroneRepository();
        updateDroneLocationUseCase = new UpdateDroneLocation(mockDroneRepository);
        getDroneLocationUseCase = new GetDroneLocation(mockDroneRepository, new MockGetDroneLocationOutputPort());
        sendCollectedPickupDataUseCase = new SendCollectedPickupData(mockDroneRepository);
    }

    @Test
    void testUpdateDroneLocation() {
        // Arrange
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 1, 100f, 100, DroneStatus.AVAILABLE, 0f);
        mockDroneRepository.save(drone);
        UpdateDroneLocationInput input = new UpdateDroneLocationInput(
                droneId,
                new Location(51.2194475, 3.2246997, 41.231),
                DroneStatus.AVAILABLE
        );

        // Act
        updateDroneLocationUseCase.execute(input);

        // Assert
        assertEquals(51.2194475, mockDroneRepository.byId(droneId).orElseThrow().getCurrentLocation().latitude());
    }

    @Test
    void testUpdateDroneStatus() {
        // Arrange
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 71, 50f, 100, DroneStatus.AVAILABLE, 12.81f);
        mockDroneRepository.save(drone);
        UpdateDroneLocationInput input = new UpdateDroneLocationInput(
                droneId,
                new Location(11.531, 6.2516, 18.631),
                DroneStatus.MAINTENANCE
        );

        // Act
        updateDroneLocationUseCase.execute(input);

        // Assert
        assertEquals(DroneStatus.MAINTENANCE, mockDroneRepository.byId(droneId).orElseThrow().getDroneStatus());
    }

    @Test
    void testGetDroneLocation() {
        // Arrange
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 71, 50f, 100, DroneStatus.BUSY, 12.81f);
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

    @Test
    void TestGetDroneLocation_currentLocationIsNull() {
        // Arrange
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 71, 50f, 100, DroneStatus.BUSY, 12.81f);
        mockDroneRepository.save(drone);

        GetDroneLocationInput input = new GetDroneLocationInput(
                drone.getDroneId(),
                UUID.randomUUID()
        );

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> getDroneLocationUseCase.execute(input));
    }

    @Test
    void testSendCollectedPickupData_success() {
        // Arrange
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 71, 50f, 100, DroneStatus.BUSY, 12.81f);
        mockDroneRepository.save(drone);
        SendCollectedPickupDataInput input = new SendCollectedPickupDataInput(
                droneId,
                37.81f,
                DroneStatus.BUSY,
                new Location(12.81d, 34.14d, 31.61d)
        );

        // Act
        sendCollectedPickupDataUseCase.execute(input);

        // Assert
        assertEquals(37.81f, mockDroneRepository.byId(droneId).orElseThrow().getCurrentWeight());
    }

    @Test
    void testSendCollectedPickupData_hugeWeight() {
        // Arrange
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 71, 50f, 100, DroneStatus.BUSY, 12.81f);
        mockDroneRepository.save(drone);

        // Act
        SendCollectedPickupDataInput input = new SendCollectedPickupDataInput(
                droneId,
                101f,
                DroneStatus.BUSY,
                new Location(12.81d, 34.14d, 31.61d)
        );

        // Assert
        assertThrows(IllegalArgumentException.class, () -> sendCollectedPickupDataUseCase.execute(input));
    }

    @Test
    void testSendCollectedPickupData_negativeWeight() {
        // Arrange
        UUID droneId = UUID.randomUUID();
        Drone drone = Drone.create(droneId, 71, 50f, 100, DroneStatus.BUSY, 12.81f);
        mockDroneRepository.save(drone);

        // Act
        SendCollectedPickupDataInput input = new SendCollectedPickupDataInput(
                droneId,
                -0.01f,
                DroneStatus.BUSY,
                new Location(12.81d, 34.14d, 31.61d)
        );

        // Assert
        assertThrows(IllegalArgumentException.class, () -> sendCollectedPickupDataUseCase.execute(input));
    }
}
