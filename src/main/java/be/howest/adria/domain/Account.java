package be.howest.adria.domain;

import java.util.UUID;

public class Account {
    private final UUID accountId;
    private final String name;
    private Subscription subscription;

    public static Account create(String name){
        return create(name, null);
    }

    public static Account create(String name, Subscription subscription){
        return create(UUID.randomUUID(), name, subscription);
    }

    public static Account create(UUID accountId, String name, Subscription subscription) {
        // Validation...
        return new Account(accountId, name, subscription);
    }

    private Account(UUID accountId, String name, Subscription subscription) {
        this.name = name;
        this.accountId = accountId;
        this.subscription = subscription;
    }

    public UUID getAccountId(){
        return accountId;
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
