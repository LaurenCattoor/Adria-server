package be.howest.adria.application.pickupdrones;

import be.howest.adria.domain.Drone;

import java.util.ArrayList;
import java.util.List;

public class GetAllAssignedToPickUpDronesOutput {
    public final List<Drone> drones = new ArrayList<>();

    public GetAllAssignedToPickUpDronesOutput(List<Drone> drones) {
        this.drones.addAll(drones);
    }
}
