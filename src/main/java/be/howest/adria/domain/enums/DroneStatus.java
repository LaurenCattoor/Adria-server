package be.howest.adria.domain.enums;

public enum DroneStatus {
    AVAILABLE,
    DISABLED,
    MAINTENANCE,
    BUSY;

    public static DroneStatus fromString(String status) {
        return DroneStatus.valueOf(status.toUpperCase());
    }
}
