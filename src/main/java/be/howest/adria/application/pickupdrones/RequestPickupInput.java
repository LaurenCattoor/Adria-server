package be.howest.adria.application.pickupdrones;

import be.howest.adria.domain.Location;
import be.howest.adria.domain.TrashType;
import java.util.UUID;

public class RequestPickupInput {
    private UUID pickupId;
    private UUID accountId;
    private UUID droneId;
    private Location location;
    private TrashType trashType;

    public RequestPickupInput( UUID pickupId, UUID accountId, UUID droneId,  Location location, TrashType trashType) {
        this.accountId = accountId;
        this.location = location;
        this.trashType = trashType;
        this.pickupId = pickupId;
        this.droneId = droneId;
    }

    public UUID getAccountId() {
        return accountId;
    }

    public Location getLocation() {
        return location;
    }

    public TrashType getTrashType() {
        return trashType;
    }

    public UUID getPickupId() {
        return pickupId;
    }

    public UUID getDroneId() {
        return droneId;
    }
}
