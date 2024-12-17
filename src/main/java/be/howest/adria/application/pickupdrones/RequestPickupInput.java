package be.howest.adria.application.pickupdrones;

import be.howest.adria.domain.Location;
import be.howest.adria.domain.enums.TrashType;

import java.util.UUID;

public class RequestPickupInput {
    public final UUID accountId;
    public final Location location;
    public final TrashType trashType;

    public RequestPickupInput(UUID accountId, Location location, TrashType trashType) {
        this.accountId = accountId;
        this.location = location;
        this.trashType = trashType;
    }
}
