package be.howest.adria.application.contracts.repositories;

import be.howest.adria.domain.Drone;
import be.howest.adria.domain.enums.DroneStatus;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DroneRepository {
    Optional<Drone> byId(UUID id);

    List<Drone> byStatus(DroneStatus status);

    void save(Drone drone);

    void remove(Drone drone);

    Optional<Drone> findAvailableDrone();
}
