package be.howest.adria.application.pickupdrones;

import be.howest.adria.domain.DroneStatus;

import java.util.UUID;

public class SendCollectedPickupDataInput {
    public final UUID droneId;
    public final double latitude;
    public final double longitude;
    public final double height;
    public final float weight;
    public final DroneStatus droneStatus;

    public SendCollectedPickupDataInput(UUID droneId, float weight, DroneStatus droneStatus, double latitude, double longitude, double height) {
        this.droneId = droneId;
        this.weight = weight;
        this.droneStatus = droneStatus;
        this.latitude = latitude;
        this.longitude = longitude;
        this.height = height;
    }
}
