package be.howest.adria.application.pickupdrones;

import be.howest.adria.domain.Pickup;
import java.util.UUID;

public class RequestPickupOutput {
    private Pickup pickup;
    private UUID droneId;
    private int estimatedArrivalTime;

    public RequestPickupOutput(Pickup pickup, UUID droneId, int estimatedArrivalTime) {
        this.pickup = pickup;
        this.droneId = droneId;
        this.estimatedArrivalTime = estimatedArrivalTime;
    }
}
