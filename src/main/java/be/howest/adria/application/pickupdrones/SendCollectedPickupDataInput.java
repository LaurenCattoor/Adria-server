package be.howest.adria.application.pickupdrones;

import be.howest.adria.domain.enums.DroneStatus;
import be.howest.adria.domain.Location;

import java.util.UUID;

public class SendCollectedPickupDataInput {
    public final UUID droneId;
    public final Location location;
    public final float weight;
    public final DroneStatus droneStatus;

    public SendCollectedPickupDataInput(UUID droneId, float weight, DroneStatus droneStatus, Location location) {
        this.droneId = droneId;
        this.weight = weight;
        this.droneStatus = droneStatus;
        this.location = location;
    }
}
