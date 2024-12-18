package be.howest.adria.domain;

import java.util.UUID;

public record PickupPoint(UUID pickupPointId, UUID accountId, String name, Location location) {

    public static PickupPoint create(UUID accountId, String name, Location location) {
        return new PickupPoint(UUID.randomUUID(), accountId, name, location);
    }

    public static PickupPoint create(UUID pickupPointId, UUID accountId, String name, Location location) {
        return new PickupPoint(pickupPointId, accountId, name, location);
    }

    @Override
    public String toString() {
        return "PickupPoint{" +
                "pickupPointId=" + pickupPointId +
                ", accountId=" + accountId +
                ", name='" + name + '\'' +
                ", location=" + location +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        PickupPoint pickupPoint = (PickupPoint) obj;
        return pickupPointId.equals(pickupPoint.pickupPointId);
    }

    @Override
    public int hashCode() {
        return pickupPointId.hashCode();
    }
}
