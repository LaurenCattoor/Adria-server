package be.howest.adria.domain;

public enum PickupStatus {
    SCHEDULED,
    BUSY,
    CANCELED,
    FAILED,
    COMPLETED;

    public static PickupStatus fromString(String status) {
        return PickupStatus.valueOf(status.toUpperCase());
    }
}
