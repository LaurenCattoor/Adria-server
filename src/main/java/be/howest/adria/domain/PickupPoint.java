package be.howest.adria.domain;

import java.util.UUID;

public record PickupPoint(UUID pickupPointId, UUID accountId, String name, Location location) {

    public static PickupPoint create(UUID accountId, String name, Location location) {
        return new PickupPoint(UUID.randomUUID(), accountId, name, location);
    }

    public static PickupPoint create(UUID pickupPointId, UUID accountId, String name, Location location) {
        return new PickupPoint(pickupPointId, accountId, name, location);
    }
}
