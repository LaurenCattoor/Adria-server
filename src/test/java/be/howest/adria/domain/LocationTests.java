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
        Location location = new Location(24.9, 9.2, 0.5);
        Location location1 = new Location(24.9, 9.2, 0.5);

        assertEquals(location, location1);
    }

    @Test
    void testLocationEquality_failure() {
        Location location = new Location(24.9, 9.2, 0.5);
        Location location1 = new Location(24.9, 9.2, 0.6);

        assertNotEquals(location, location1);
    }
}
