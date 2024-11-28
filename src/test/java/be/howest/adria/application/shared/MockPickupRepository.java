package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.repositories.PickupRepository;
import be.howest.adria.domain.Pickup;
import be.howest.adria.domain.PickupStatus;

import java.util.*;

public class MockPickupRepository implements PickupRepository {
    private final List<Pickup> pickups = new ArrayList<>();

    @Override
    public List<Pickup> findAll() {
        return pickups;
    }

    @Override
    public List<Pickup> byAccountId(UUID accountId) {
        return pickups.stream()
                .filter(pickup -> pickup.getAccountId().equals(accountId))
                .sorted(Comparator.comparing(Pickup::getPickupTime))
                .toList();
    }

    @Override
    public List<Pickup> byAccountIdAndStatus(UUID accountId, PickupStatus status) {
        return pickups.stream()
                .filter(pickup -> pickup.getAccountId().equals(accountId))
                .filter(pickup -> pickup.getStatus().equals(status))
                .sorted(Comparator.comparing(Pickup::getPickupTime))
                .toList();
    }

    @Override
    public Optional<Pickup> byId(UUID id) {
        return pickups.stream()
                .filter(pickup -> pickup.getPickupId().equals(id))
                .findFirst();
    }

    @Override
    public void save(Pickup pickup) {
        remove(pickup);
        pickups.add(pickup);
    }

    public void remove(Pickup pickup) {
        pickups.remove(pickup);
    }
}
