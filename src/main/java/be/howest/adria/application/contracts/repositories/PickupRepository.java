package be.howest.adria.application.contracts.repositories;

import be.howest.adria.domain.Pickup;
import be.howest.adria.domain.enums.PickupStatus;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PickupRepository {
    List<Pickup> findAll();

    List<Pickup> byAccountId(UUID accountId);

    List<Pickup> byAccountIdAndStatus(UUID accountId, PickupStatus status);

    Optional<Pickup> byId(UUID id);

    void save(Pickup pickup);

}
