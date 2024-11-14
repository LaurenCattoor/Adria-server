package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.repositories.DroneRepository;
import be.howest.adria.domain.Drone;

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
    public void save(Drone drone) {
        remove(drone);
        drones.add(drone);
    }

    @Override
    public void remove(Drone drone) {
        drones.remove(drone);
    }
}
