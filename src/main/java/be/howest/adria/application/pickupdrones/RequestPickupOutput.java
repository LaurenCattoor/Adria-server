package be.howest.adria.application.pickupdrones;

import be.howest.adria.domain.Pickup;

public class RequestPickupOutput {
    public final Pickup pickup;
    public final int estimatedArrivalTime;

    public RequestPickupOutput(Pickup pickup, int estimatedArrivalTime) {
        this.pickup = pickup;
        this.estimatedArrivalTime = estimatedArrivalTime;
    }
}
