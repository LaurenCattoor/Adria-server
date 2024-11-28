package be.howest.adria.application.pickupdrones;

import be.howest.adria.domain.Pickup;

import java.util.List;

public class GetPickupsByAccountIdOutput {
    public final List<Pickup> pickups;

    public GetPickupsByAccountIdOutput(List<Pickup> pickups) {
        this.pickups = pickups;
    }
}
