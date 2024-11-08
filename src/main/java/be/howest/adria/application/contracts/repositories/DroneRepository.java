package be.howest.adria.application.contracts.repositories;

import be.howest.adria.domain.Drone;

import java.util.Optional;
import java.util.UUID;

public interface DroneRepository {
    Optional<Drone> byId(UUID id);

    void save(Drone drone);

    void remove(Drone drone);
}
