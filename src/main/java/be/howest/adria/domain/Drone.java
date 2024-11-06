package be.howest.adria.domain;

import java.util.UUID;

public class Drone {
    private final UUID droneId;
    private int amountOfFlights = 0;
    private final float maxCapacity;
    private Location currentLocation;
    private DroneStatus status;

    public Drone(float maxCapacity, Location currentLocation, DroneStatus status) {
        this(UUID.randomUUID(), 0, maxCapacity, currentLocation, status);
    }

    public Drone (UUID droneId, int amountOfFlights, float maxCapacity, Location currentLocation, DroneStatus status) {
        this.droneId = droneId;
        this.maxCapacity = maxCapacity;
        this.amountOfFlights = amountOfFlights;
        this.currentLocation = currentLocation;
        this.status = status;
    }

    public UUID getDroneId(){
        return droneId;
    }

    public int getAmountOfFlights(){
        return amountOfFlights;
    }

    public float getMaxCapacity(){
        return maxCapacity;
    }

    public Location getCurrentLocation(){
        return currentLocation;
    }

    public DroneStatus getDroneStatus(){
        return status;
    }

    public void setCurrentLocation(Location l){
        currentLocation = l;
    }

    public void setDroneStatus(DroneStatus status){
        this.status = status;
    }

    public void incrementFlights(){
        amountOfFlights++;
    }

    public boolean isAvailable(){
        return status.equals(DroneStatus.AVAILABLE);
    }

}
