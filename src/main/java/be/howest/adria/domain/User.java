package be.howest.adria.domain;

import java.util.UUID;

public class User {
    private final UUID userId;
    private final String name;
    private Subscription subscription;

    public static User create(String name){
        return create(name, null);
    }

    public static User create(String name, Subscription subscription){
        return create(UUID.randomUUID(), name, subscription);
    }

    public static User create(UUID userId, String name, Subscription subscription) {
        // Validation...
        return new User(userId, name, subscription);
    }

    private User(UUID userId, String name, Subscription subscription) {
        this.name = name;
        this.userId = userId;
        this.subscription = subscription;
    }

    public UUID getUserId(){
        return userId;
    }

    public String getName(){
        return name;
    }

    public Subscription getSubscription(){
        return subscription;
    }

    public void setSubscription(Subscription s){
        this.subscription = s;
    }

}
