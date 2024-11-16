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
}