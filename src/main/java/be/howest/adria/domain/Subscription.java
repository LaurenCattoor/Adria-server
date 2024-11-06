package be.howest.adria.domain;

import java.util.Date;
import java.util.UUID;

public class Subscription {
    private final UUID subscriptionId;
    private final Date startDate;
    private final float price;
    private Date endDate;

    public static Subscription create(Date startDate, float price, Date endDate) {
        return create(UUID.randomUUID(), startDate, price, endDate);
    }

    public static Subscription create(UUID subscriptionId, Date startDate, float price, Date endDate) {
        // Validation...
        return new Subscription(subscriptionId, startDate, price, endDate);
    }

    private Subscription(UUID subscriptionId, Date startDate, float price, Date endDate) {
        this.subscriptionId = subscriptionId;
        this.startDate = startDate;
        this.price = price;
        this.endDate = endDate;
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

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }
}
