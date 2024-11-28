package be.howest.adria.application.pickupdrones;

import be.howest.adria.application.contracts.repositories.DroneRepository;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.Drone;
import be.howest.adria.domain.Location;

import java.util.NoSuchElementException;

public class SendCollectedPickupData implements UseCase<SendCollectedPickupDataInput> {
    private final DroneRepository droneRepository;

    public SendCollectedPickupData(DroneRepository droneRepository) {
        this.droneRepository = droneRepository;
    }

    @Override
    public void execute(SendCollectedPickupDataInput input) {
        Drone drone = droneRepository.byId(input.droneId)
                .orElseThrow(() -> new NoSuchElementException("Drone with id " + input.droneId + " not found"));

        if (input.weight < 0)
            throw new IllegalArgumentException("Weight cannot be negative");

        if (input.weight > drone.getMaxCapacity())
            throw new IllegalArgumentException("Weight exceeds drone's maximum capacity");

        drone.setCurrentWeight(input.weight);
        drone.setCurrentLocation(new Location(input.latitude, input.longitude, input.height));
        drone.setDroneStatus(input.droneStatus);

        droneRepository.save(drone);
    }
}
