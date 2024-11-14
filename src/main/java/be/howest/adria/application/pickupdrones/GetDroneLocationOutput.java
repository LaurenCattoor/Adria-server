package be.howest.adria.application.pickupdrones;

import be.howest.adria.domain.Location;

public class GetDroneLocationOutput {
    public final Location location;

    public GetDroneLocationOutput(Location location) {
        this.location = location;
    }
}
