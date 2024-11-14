package be.howest.adria.application.pickupdrones;

import be.howest.adria.domain.Pickup;
import java.util.UUID;

public class RequestPickupOutput {
    private Pickup pickup;
    private UUID drone_id;
    private int estimatedArrivalTime;

    public RequestPickupOutput(Pickup pickup, UUID drone_id, int estimatedArrivalTime) {
        this.pickup = pickup;
        this.drone_id = drone_id;
        this.estimatedArrivalTime = estimatedArrivalTime;
    }
}
