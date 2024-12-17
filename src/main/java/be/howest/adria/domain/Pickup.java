package be.howest.adria.domain;

import be.howest.adria.domain.enums.PickupStatus;
import be.howest.adria.domain.enums.TrashType;

import java.util.Date;
import java.util.UUID;

public class Pickup {
    private final UUID pickupId;
    private final UUID accountId;
    private final UUID droneId;
    private Date pickupTime;
    private Location pickupLocation;
    private PickupStatus pickupStatus;
    private final TrashType trashType;

    public static Pickup create(UUID droneId, UUID accountId, Date pickupTime, Location pickupLocation, PickupStatus pickupStatus, TrashType trashType){
        return create(UUID.randomUUID(), accountId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);
    }

    public static Pickup create(UUID pickupId, UUID accountId, UUID droneId, Date pickupTime, Location pickupLocation, PickupStatus pickupStatus, TrashType trashType){
        // Validation...
        return new Pickup(pickupId, accountId, droneId, pickupTime, pickupLocation, pickupStatus, trashType);
    }

    private Pickup(UUID pickupId, UUID accountId, UUID droneId, Date pickupTime, Location pickupLocation, PickupStatus pickupStatus, TrashType trashType){
        this.pickupId = pickupId;
        this.droneId = droneId;
        this.accountId = accountId;
        this.pickupTime = pickupTime;
        this.pickupLocation = pickupLocation;
        this.pickupStatus = pickupStatus;
        this.trashType = trashType;
    }

    public UUID getAccountId() {
        return accountId;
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

    @Override
    public String toString() {
        return "Pickup{" +
                "pickupId=" + pickupId +
                ", accountId=" + accountId +
                ", droneId=" + droneId +
                ", pickupTime=" + pickupTime +
                ", pickupLocation=" + pickupLocation +
                ", pickupStatus=" + pickupStatus +
                ", trashType=" + trashType +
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

        Pickup pickup = (Pickup) obj;
        return pickupId.equals(pickup.pickupId);
    }

    @Override
    public int hashCode() {
        return pickupId.hashCode();
    }
}
