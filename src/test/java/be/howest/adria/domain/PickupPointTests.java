package be.howest.adria.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class PickupPointTests {
    private PickupPoint pickupPoint;

    @BeforeEach
    void setUp() {
        UUID pickupPointId = UUID.randomUUID();
        Location location = new Location(24.9, 9.2, 0.5);
        pickupPoint = PickupPoint.create(pickupPointId, "home", location);
    }

    @Test
    void testCreatePickupPoint_WithValidInput_ShouldCreatePickupPoint() {
        // Arrange
        UUID pickupPointId = UUID.randomUUID();
        Location location = new Location(24.9, 9.2, 0.5);

        // Act
        PickupPoint newPickupPoint = PickupPoint.create(pickupPointId, UUID.randomUUID(), "home", location);

        // Assert
        assertNotNull(newPickupPoint);
        assertEquals(pickupPointId, newPickupPoint.pickupPointId());
        assertEquals(location, newPickupPoint.location());
    }

    @Test
    void testGetPickupPointDetails_ShouldReturnCorrectDetails() {
        // Act
        UUID pickupPointId = pickupPoint.pickupPointId();
        Location location = pickupPoint.location();

        // Assert
        assertEquals(pickupPointId, pickupPoint.pickupPointId());
        assertEquals(new Location(24.9, 9.2, 0.5), location);
    }

    @Test
    void testPickupPointEquality_success() {
        // Arrange
        UUID pickupPointId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        Location location = new Location(24.9, 9.2, 0.5);
        PickupPoint pickupPoint1 = PickupPoint.create(pickupPointId, accountId, "home", location);
        PickupPoint pickupPoint2 = PickupPoint.create(pickupPointId, accountId, "home", location);

        // Act
        boolean result = pickupPoint1.equals(pickupPoint2);

        // Assert
        assertTrue(result);
    }

    @Test
    void testPickupPointEquality_failure() {
        // Arrange
        UUID pickupPointId = UUID.randomUUID();
        Location location = new Location(24.9, 9.2, 0.5);
        PickupPoint pickupPoint1 = PickupPoint.create(pickupPointId, "home", location);
        PickupPoint pickupPoint2 = PickupPoint.create(UUID.randomUUID(), "home", location);

        // Act
        boolean result = pickupPoint1.equals(pickupPoint2);

        // Assert
        assertFalse(result);
    }
}