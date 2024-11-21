package be.howest.adria.application.pickupdrones;

import java.util.UUID;

public class CreatePickupPointInput {
    public final UUID adriaId;
    public final String locationName;
    public final double latitude;
    public final double longitude;
    public final double height;

    public CreatePickupPointInput(UUID adriaId, String locationName, double latitude, double longitude, double height) {
        this.adriaId = adriaId;
        this.locationName = locationName;
        this.latitude = latitude;
        this.longitude = longitude;
        this.height = height;
    }
}
