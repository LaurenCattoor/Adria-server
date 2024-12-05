package be.howest.adria.application.pickupdrones;

import be.howest.adria.domain.Location;

import java.util.UUID;

public class CreatePickupPointInput {
    public final UUID adriaId;
    public final String locationName;
    public final Location location;

    public CreatePickupPointInput(UUID adriaId, String locationName, Location location) {
        this.adriaId = adriaId;
        this.locationName = locationName;
        this.location = location;
    }
}
