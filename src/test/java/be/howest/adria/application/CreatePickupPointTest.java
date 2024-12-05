package be.howest.adria.application;

import be.howest.adria.application.pickupdrones.CreatePickupPoint;
import be.howest.adria.application.pickupdrones.CreatePickupPointInput;
import be.howest.adria.application.shared.MockPickupPointRepository;
import be.howest.adria.domain.Location;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CreatePickupPointTest {
    private MockPickupPointRepository mockPickupPointRepository;
    private CreatePickupPoint createPickupPointUseCase;

    @BeforeEach
    void setUp() {
        mockPickupPointRepository = new MockPickupPointRepository();
        createPickupPointUseCase = new CreatePickupPoint(mockPickupPointRepository);
    }

    @Test
    void testCreatePickupPoint_WithValidInput_ShouldCreatePickupPoint() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        CreatePickupPointInput input = new CreatePickupPointInput(
                accountId,
                "home",
                new Location(24.9, 9.2, 0.5)
        );

        // Act
        createPickupPointUseCase.execute(input);

        // Assert
        assertFalse(mockPickupPointRepository.byAccountId(accountId).isEmpty());
    }

    @Test
    void testCreatePickupPoint_WithInvalidInput_ShouldThrowException() {
        // Arrange
        UUID pickupPointId = UUID.randomUUID();
        CreatePickupPointInput input = new CreatePickupPointInput(
                pickupPointId,
                null,
                new Location(24.9, 9.2, 0.5)
        );

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> createPickupPointUseCase.execute(input));
    }
}