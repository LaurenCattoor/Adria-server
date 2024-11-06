package be.howest.adria.domain;

import java.util.UUID;

public class User {
    private final UUID userId;
    private final String name;
    private Subscription subscription;

    public User(String name){
        this(name, null);
    }

    public User(String name, Subscription subscription) {
        this(UUID.randomUUID(), name, subscription);
    }

    public User(UUID userId, String name, Subscription subscription) {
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
