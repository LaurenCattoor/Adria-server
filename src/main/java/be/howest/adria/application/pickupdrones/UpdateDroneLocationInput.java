package be.howest.adria.application.pickupdrones;

import be.howest.adria.domain.enums.DroneStatus;
import be.howest.adria.domain.Location;

import java.util.UUID;

public class UpdateDroneLocationInput {
    public final UUID droneId;
    public final Location location;
    public final DroneStatus status;

    public UpdateDroneLocationInput(UUID droneId, Location location, DroneStatus status) {
        this.droneId = droneId;
        this.location = location;
        this.status = status;
    }
}
