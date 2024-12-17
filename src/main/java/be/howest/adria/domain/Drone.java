package be.howest.adria.domain;

import be.howest.adria.domain.enums.DroneStatus;

import java.util.Objects;
import java.util.UUID;

public class Drone {
    private final UUID droneId;
    private int amountOfFlights;
    private final float maxCapacity;
    private float currentWeight;
    private Location currentLocation;
    private DroneStatus status;
    private float condition;

    public static Drone create(float maxCapacity, DroneStatus status) {
        return create(UUID.randomUUID(), 0, maxCapacity, 100f, status, 0);
    }

    public static Drone create(UUID droneId, int amountOfFlights, float maxCapacity, float condition, DroneStatus status, float currentWeight) {
        // Validation...
        return new Drone(droneId, amountOfFlights, maxCapacity, condition, status, currentWeight);
    }

    private Drone(UUID droneId, int amountOfFlights, float maxCapacity, float condition, DroneStatus status, float currentWeight) {
        this.droneId = droneId;
        this.maxCapacity = maxCapacity;
        this.amountOfFlights = amountOfFlights;
        this.condition = condition;
        this.status = status;
        this.currentWeight = currentWeight;
    }

    public UUID getDroneId() {
        return droneId;
    }

    public int getAmountOfFlights() {
        return amountOfFlights;
    }

    public float getCurrentWeight() {
        return currentWeight;
    }

    public float getCondition() {
        return this.condition;
    }

    public float getMaxCapacity() {
        return maxCapacity;
    }

    public Location getCurrentLocation() {
        return currentLocation;
    }

    public DroneStatus getDroneStatus() {
        return status;
    }

    public void setCurrentLocation(Location l) {
        currentLocation = l;
    }

    public void setCurrentWeight(float weight) {
        currentWeight = weight;
    }

    public void setDroneStatus(DroneStatus status) {
        this.status = status;
    }

    public void setCondition(float condition) {
        this.condition = condition;
    }

    public void addWeight(float weight) {
        currentWeight += weight;
    }

    public void incrementFlights() {
        amountOfFlights++;
    }

    public boolean isAvailable() {
        return status.equals(DroneStatus.AVAILABLE);
    }

    @Override
    public String toString() {
        return "Drone{" +
                "droneId=" + droneId +
                ", amountOfFlights=" + amountOfFlights +
                ", maxCapacity=" + maxCapacity +
                ", currentWeight=" + currentWeight +
                ", currentLocation=" + currentLocation +
                ", status=" + status +
                ", condition=" + condition +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Drone drone = (Drone) obj;
        return Float.compare(drone.maxCapacity, maxCapacity) == 0 &&
                Float.compare(drone.currentWeight, currentWeight) == 0 &&
                Float.compare(drone.condition, condition) == 0 &&
                droneId.equals(drone.droneId) &&
                amountOfFlights == drone.amountOfFlights &&
                Objects.equals(currentLocation, drone.currentLocation) &&
                status == drone.status;
    }

    @Override
    public int hashCode() {
        return droneId.hashCode();
    }
}
