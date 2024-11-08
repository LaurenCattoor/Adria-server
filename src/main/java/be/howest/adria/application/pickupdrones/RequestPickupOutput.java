package be.howest.adria.application.pickupdrones;

import be.howest.adria.domain.Pickup;
import be.howest.adria.domain.Drone;

public class RequestPickupOutput {
    private Pickup pickup;
    private Drone drone;
    private int estimatedArrivalTime;

    public RequestPickupOutput(Pickup pickup, Drone drone, int estimatedArrivalTime) {
        this.pickup = pickup;
        this.drone = drone;
        this.estimatedArrivalTime = estimatedArrivalTime;
    }

    public Pickup getPickup() {
        return pickup;
    }

    public Drone getDrone() {
        return drone;
    }

    public int getEstimatedArrivalTime() {
        return estimatedArrivalTime;
    }
}
