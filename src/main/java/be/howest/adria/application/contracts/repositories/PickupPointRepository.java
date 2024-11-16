package be.howest.adria.application.contracts.repositories;

import be.howest.adria.domain.PickupPoint;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PickupPointRepository {
    Optional<PickupPoint> byId(UUID id);

    List<PickupPoint> byAccountId(UUID accountId);

    void save(PickupPoint pickupPoint);

    void remove(PickupPoint pickupPoint);
}
