package be.howest.adria.application.pickupdrones;

import be.howest.adria.domain.DroneStatus;

import java.util.UUID;

public class UpdateDroneLocationInput {
    public final UUID droneId;
    public final double latitude;
    public final double longitude;
    public final double height;
    public final DroneStatus status;

    public UpdateDroneLocationInput(UUID droneId, double latitude, double longitude, double height, DroneStatus status) {
        this.droneId = droneId;
        this.latitude = latitude;
        this.longitude = longitude;
        this.height = height;
        this.status = status;
    }
}
