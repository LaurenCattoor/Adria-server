package be.howest.adria.application.pickupdrones;

import be.howest.adria.domain.Location;
import be.howest.adria.domain.TrashType;
import java.util.UUID;

public class RequestPickupInput {
    private final UUID pickupId;
    private final UUID accountId;
    private final Location location;
    private final TrashType trashType;

    public RequestPickupInput( UUID pickupId, UUID accountId, Location location, TrashType trashType) {
        this.accountId = accountId;
        this.location = location;
        this.trashType = trashType;
        this.pickupId = pickupId;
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
}
