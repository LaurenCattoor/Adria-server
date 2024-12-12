package be.howest.adria.domain;

import com.google.gson.Gson;
import io.vertx.core.json.JsonObject;

public record Location(double latitude, double longitude, double height) {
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

    @Override
    public String toString() {
        return "Location{" +
                "latitude=" + latitude +
                ", longitude=" + longitude +
                ", height=" + height +
                '}';
    }
}
