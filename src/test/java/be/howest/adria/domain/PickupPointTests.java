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
        pickupPoint = PickupPoint.create(pickupPointId, UUID.randomUUID(), "home", location);
    }

    @Test
    void testCreatePickupPoint_WithValidInput_ShouldCreatePickupPoint() {
        UUID pickupPointId = UUID.randomUUID();
        Location location = new Location(24.9, 9.2, 0.5);

        PickupPoint newPickupPoint = PickupPoint.create(pickupPointId, UUID.randomUUID(), "home", location);

        assertNotNull(newPickupPoint);
        assertEquals(pickupPointId, newPickupPoint.pickupPointId());
        assertEquals(location, newPickupPoint.location());
    }

    @Test
    void testGetPickupPointDetails_ShouldReturnCorrectDetails() {
        UUID pickupPointId = pickupPoint.pickupPointId();
        Location location = pickupPoint.location();

        assertEquals(pickupPointId, pickupPoint.pickupPointId());
        assertEquals(new Location(24.9, 9.2, 0.5), location);
    }

    @Test
    void testPickupPointEquality_success() {
        UUID pickupPointId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();
        Location location = new Location(24.9, 9.2, 0.5);
        PickupPoint pickupPoint1 = PickupPoint.create(pickupPointId, accountId, "home", location);
        PickupPoint pickupPoint2 = PickupPoint.create(pickupPointId, accountId, "home", location);

        assertEquals(pickupPoint1, pickupPoint2);
        assertEquals(pickupPoint1.hashCode(), pickupPoint2.hashCode());
    }

    @Test
    void testPickupPointEquality_failure() {
        UUID pickupPointId = UUID.randomUUID();
        Location location = new Location(24.9, 9.2, 0.5);
        PickupPoint pickupPoint1 = PickupPoint.create(pickupPointId, UUID.randomUUID(), "home", location);
        PickupPoint pickupPoint2 = PickupPoint.create(UUID.randomUUID(), UUID.randomUUID(), "home", location);

        assertNotEquals(pickupPoint1, pickupPoint2);
        assertNotEquals(pickupPoint1.hashCode(), pickupPoint2.hashCode());
    }

    @Test
    void testEqualsWithSameObject() {
        assertEquals(pickupPoint, pickupPoint);
    }

    @Test
    void testEqualsWithNull() {
        assertNotEquals(null, pickupPoint);
    }

    @Test
    void testHashCodeConsistency() {
        int initialHashCode = pickupPoint.hashCode();
        assertEquals(initialHashCode, pickupPoint.hashCode());
    }

    @Test
    void testPickupPointToString() {
        String expectedResult = String.format("PickupPoint{pickupPointId=%s, accountId=%s, name='home', location=Location{latitude=24.9, longitude=9.2, height=0.5}}",
                pickupPoint.pickupPointId(), pickupPoint.accountId());
        String result = pickupPoint.toString();

        assertEquals(expectedResult, result);
    }

    @Test
    void testEqualsWithDifferentClass() {
        Object differentObject = new Object();
        assertNotEquals(pickupPoint, differentObject);
    }
}