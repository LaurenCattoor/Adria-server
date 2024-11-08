package be.howest.adria.application.pickupdrones;

import be.howest.adria.domain.Location;
import be.howest.adria.domain.TrashType;
import java.util.UUID;

public class RequestPickupInput {
    private UUID accountId;
    private Location location;
    private TrashType trashType;

    public RequestPickupInput(UUID accountId, Location location, TrashType trashType) {
        this.accountId = accountId;
        this.location = location;
        this.trashType = trashType;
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
}
