package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.repositories.PickupPointRepository;
import be.howest.adria.domain.PickupPoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class MockPickupPointRepository implements PickupPointRepository {
    private final List<PickupPoint> pickupPoints = new ArrayList<>();

    @Override
    public Optional<PickupPoint> byId(UUID id) {
        return pickupPoints.stream()
                .filter(pickupPoint -> pickupPoint.pickupPointId().equals(id))
                .findFirst();
    }

    @Override
    public List<PickupPoint> byAccountId(UUID accountId) {
        return pickupPoints.stream()
                .filter(pickupPoint -> pickupPoint.accountId().equals(accountId))
                .toList();
    }

    @Override
    public void save(PickupPoint pickupPoint) {
        remove(pickupPoint);
        pickupPoints.add(pickupPoint);
    }

    @Override
    public void remove(PickupPoint pickupPoint) {
        pickupPoints.remove(pickupPoint);
    }
}
