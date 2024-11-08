package be.howest.adria.domain;

public enum DroneStatus {
    AVAILABLE,
    DISABLED,
    MAINTENANCE,
    BUSY;

    public static boolean isValid(String status) {
        for (DroneStatus droneStatus : DroneStatus.values()) {
            if (droneStatus.name().equals(status)) {
                return true;
            }
        }
        return false;
    }
}
