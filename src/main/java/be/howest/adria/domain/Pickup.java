package be.howest.adria.domain;

import java.util.Date;
import java.util.UUID;

public class Pickup {
    private final UUID pickupId;
    private final UUID droneId;
    private Date pickupTime;
    private Location pickupLocation;
    private PickupStatus pickupStatus;
    private final TrashType trashType;

    public static Pickup create(UUID droneId, Date pickupTime, Location pickupLocation, PickupStatus pickupStatus, TrashType trashType){
        return create(UUID.randomUUID(), droneId, pickupTime, pickupLocation, pickupStatus, trashType);
    }

    public static Pickup create(UUID pickupId, UUID droneId, Date pickupTime, Location pickupLocation, PickupStatus pickupStatus, TrashType trashType){
        // Validation...
        return new Pickup(pickupId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);
    }

    private Pickup(UUID pickupId, UUID droneId, Date pickupTime, Location pickupLocation, PickupStatus pickupStatus, TrashType trashType){
        this.pickupId = pickupId;
        this.droneId = droneId;
        this.pickupTime = pickupTime;
        this.pickupLocation = pickupLocation;
        this.pickupStatus = pickupStatus;
        this.trashType = trashType;
    }

    public UUID getPickupId(){
        return pickupId;
    }

    public UUID getDroneId(){
        return droneId;
    }

    public Date getPickupTime(){
        return pickupTime;
    }

    public Location getPickupLocation(){
        return pickupLocation;
    }

    public PickupStatus getStatus(){
        return pickupStatus;
    }

    public TrashType getTrashType(){
        return trashType;
    }

    public void setPickupStatus(PickupStatus pickupStatus){
        this.pickupStatus = pickupStatus;
    }

    public void setPickupLocation(Location pickupLocation){
        this.pickupLocation = pickupLocation;
    }

    public void setPickupTime(Date pickupTime){
        this.pickupTime = pickupTime;
    }
}
