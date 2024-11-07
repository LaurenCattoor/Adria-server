package be.howest.adria.application.pickupdrones;

import java.util.UUID;

public class UpdateDroneLocationInput {
    public final UUID droneId;
    public final double latitude;
    public final double longitude;
    public final double height;

    public UpdateDroneLocationInput(UUID droneId, double latitude, double longitude, double height) {
        this.droneId = droneId;
        this.latitude = latitude;
        this.longitude = longitude;
        this.height = height;
    }
}
