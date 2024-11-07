package be.howest.adria.application.contracts.repositories;

import be.howest.adria.domain.Subscription;

import java.util.UUID;

public interface SubscriptionRepository {

    Subscription byId(UUID id);

    void save(Subscription subscription);
}
