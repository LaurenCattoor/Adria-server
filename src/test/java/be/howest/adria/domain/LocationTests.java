package be.howest.adria.domain;

import be.howest.adria.infrastructure.persistence.repositories.mappers.LocationMapper;
import io.vertx.core.json.JsonObject;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LocationTests {
    @Test
    void testCreateLocation() {
        Location location = new Location(24.9, 9.2, 0.5);
        assertNotNull(location);
    }

    @Test
    void testGetLatitude() {
        Location location = new Location(24.9, 9.2, 0.5);
        assertEquals(24.9, location.latitude());
    }

    @Test
    void testGetLongitude() {
        Location location = new Location(24.9, 9.2, 0.5);
        assertEquals(9.2, location.longitude());
    }

    @Test
    void testGetHeight() {
        Location location = new Location(24.9, 9.2, 0.5);
        assertEquals(0.5, location.height());
    }

    @Test
    void testToJson() {
        Location location = new Location(24.9, 9.2, 0.5);
        String json = LocationMapper.toJson(location);
        assertEquals("{\"latitude\":24.9,\"longitude\":9.2,\"height\":0.5}", json);
    }

    @Test
    void testFromJsonStr() {
        String json = "{\"latitude\":24.9,\"longitude\":9.2,\"height\":0.5}";
        Location location = LocationMapper.fromJsonStr(json);
        assertEquals(24.9, location.latitude());
        assertEquals(9.2, location.longitude());
        assertEquals(0.5, location.height());
    }

    @Test
    void testFromJsonObj() {
        String json = "{\"latitude\":24.9,\"longitude\":9.2,\"height\":0.5}";
        JsonObject locationObject = new JsonObject(json);
        Location location = LocationMapper.fromJsonObj(locationObject);
        assertEquals(24.9, location.latitude());
        assertEquals(9.2, location.longitude());
        assertEquals(0.5, location.height());
    }

    @Test
    void testLocationEquality_success() {
        Location location1 = new Location(24.9, 9.2, 0.5);
        Location location2 = new Location(24.9, 9.2, 0.5);
        assertEquals(location1, location2);
        assertEquals(location1.hashCode(), location2.hashCode());
    }

    @Test
    void testLocationEquality_failure() {
        Location location1 = new Location(24.9, 9.2, 0.5);
        Location location2 = new Location(24.9, 9.2, 0.6);
        assertNotEquals(location1, location2);
        assertNotEquals(location1.hashCode(), location2.hashCode());
    }

    @Test
    void testEqualsWithSameObject() {
        Location location = new Location(24.9, 9.2, 0.5);
        boolean equals = location.equals(location);
        assertTrue(equals);
    }

    @Test
    void testEqualsWithNull() {
        Location location = new Location(24.9, 9.2, 0.5);
        boolean equals = location.equals(null);
        assertFalse(equals);
    }

    @Test
    void testEqualsWithDifferentClass() {
        Object differentObject = new Object();
        Location location = new Location(24.9, 9.2, 0.5);
        boolean equals = location.equals(differentObject);
        assertFalse(equals);
    }

    @Test
    void testHashCodeConsistency() {
        Location location = new Location(24.9, 9.2, 0.5);
        int initialHashCode = location.hashCode();
        assertEquals(initialHashCode, location.hashCode());
    }

    @Test
    void testLocationToString() {
        Location location = new Location(24.9, 9.2, 0.5);
        String expectedResult = "Location{latitude=24.9, longitude=9.2, height=0.5}";
        assertEquals(expectedResult, location.toString());
    }

    @Test
    void testEqualsWithDifferentLatitude() {
        Location location1 = new Location(24.9, 9.2, 0.5);
        Location location2 = new Location(25.0, 9.2, 0.5);
        assertNotEquals(location1, location2);
    }

    @Test
    void testEqualsWithDifferentLongitude() {
        Location location1 = new Location(24.9, 9.2, 0.5);
        Location location2 = new Location(24.9, 9.3, 0.5);
        assertNotEquals(location1, location2);
    }

    @Test
    void testEqualsWithDifferentHeight() {
        Location location1 = new Location(24.9, 9.2, 0.5);
        Location location2 = new Location(24.9, 9.2, 0.6);
        assertNotEquals(location1, location2);
    }
}