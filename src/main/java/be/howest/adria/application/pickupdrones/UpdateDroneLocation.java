package be.howest.adria.application.pickupdrones;

import be.howest.adria.application.contracts.repositories.DroneRepository;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.Drone;
import be.howest.adria.domain.Location;

import java.util.NoSuchElementException;

public class UpdateDroneLocation implements UseCase<UpdateDroneLocationInput> {
    private final DroneRepository droneRepository;

    public UpdateDroneLocation(DroneRepository droneRepository) {
        this.droneRepository = droneRepository;
    }

    public void execute(UpdateDroneLocationInput input) {
        Drone drone = droneRepository.byId(input.droneId)
                .orElseThrow(() -> new NoSuchElementException("Drone by ID not found"));

        Location newLocation = new Location(
                input.latitude,
                input.longitude,
                input.height
        );

        drone.setCurrentLocation(newLocation);
        drone.setDroneStatus(input.status);

        droneRepository.save(drone);
    }
}
