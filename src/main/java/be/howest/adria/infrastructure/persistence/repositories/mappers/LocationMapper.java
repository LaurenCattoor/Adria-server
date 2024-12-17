package be.howest.adria.infrastructure.persistence.repositories.mappers;

import be.howest.adria.domain.Location;
import com.google.gson.Gson;
import io.vertx.core.json.JsonObject;

public class LocationMapper {
    private LocationMapper() {
    }

    public static String toJson(Location location) {
        return new Gson().toJson(location);
    }

    public static Location fromJsonStr(String json) {
        JsonObject locationObject = new JsonObject(json);
        return fromJsonObj(locationObject);
    }

    public static Location fromJsonObj(JsonObject json) {
        return new Location(
                json.getDouble("latitude"),
                json.getDouble("longitude"),
                json.getDouble("height")
        );
    }
}
