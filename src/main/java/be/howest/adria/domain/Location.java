package be.howest.adria.domain;

import com.google.gson.Gson;
import io.vertx.core.json.JsonObject;

public record Location(double latitude, double longitude, double height) {
    public static String toJson(Location location) {
        return new Gson().toJson(location);
    }

    public static Location fromJson(String json) {
        JsonObject locationObject = new Gson().fromJson(json, JsonObject.class);
        return new Location(
                locationObject.getDouble("latitude"),
                locationObject.getDouble("longitude"),
                locationObject.getDouble("height")
        );
    }
}
