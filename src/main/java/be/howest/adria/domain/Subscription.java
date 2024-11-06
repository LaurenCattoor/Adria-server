package be.howest.adria.domain;

import java.util.Date;
import java.util.UUID;

public class Subscription {
    private final UUID subscriptionId;
    private final Date startDate;
    private final float price;
    private Date endDate;

    public Subscription(UUID subscriptionId, Date startDate, float price) {
        this.subscriptionId = subscriptionId;
        this.startDate = startDate;
        this.price = price;
    }

    public Subscription(Date startDate, float price) {
        this(UUID.randomUUID(), startDate, price);
    }

    public boolean isActive(){
        // To be implemented...
        return false;
    }

    public UUID getSubscriptionId() {
        return subscriptionId;
    }

    public Date getStartDate() {
        return startDate;
    }

    public float getPrice() {
        return price;
    }

    public Date getEndDate() {
        return endDate;
    }
}
