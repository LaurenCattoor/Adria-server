package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.repositories.DroneRepository;
import be.howest.adria.domain.Drone;
import be.howest.adria.domain.DroneStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class MockDroneRepository implements DroneRepository {
    private final List<Drone> drones = new ArrayList<>();

    @Override
    public Optional<Drone> byId(UUID droneId) {
        return drones.stream()
                .filter(drone -> drone.getDroneId().equals(droneId))
                .findFirst();
    }

    @Override
    public List<Drone> byStatus(DroneStatus status) {
        return drones.stream()
                .filter(drone -> drone.getDroneStatus().equals(status))
                .toList();
    }

    @Override
    public void save(Drone drone) {
        remove(drone);
        drones.add(drone);
    }

    @Override
    public void remove(Drone drone) {
        drones.remove(drone);
    }

    @Override
    public Optional<Drone> findAvailableDrone() {
        List<Drone> availableDrones = byStatus(DroneStatus.AVAILABLE);
        return availableDrones.isEmpty() ? Optional.empty() : Optional.of(availableDrones.get(0));
    }
}
