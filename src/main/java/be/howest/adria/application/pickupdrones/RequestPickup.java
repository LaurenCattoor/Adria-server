package be.howest.adria.application.pickupdrones;

import be.howest.adria.application.contracts.repositories.DroneRepository;
import be.howest.adria.application.contracts.repositories.PickupRepository;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.Drone;
import be.howest.adria.domain.Pickup;
import be.howest.adria.domain.PickupStatus;

import java.security.SecureRandom;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

public class RequestPickup implements UseCase<RequestPickupInput> {

    private final PickupRepository pickupRepository;
    private final DroneRepository droneRepository;
    private final OutputPort<RequestPickupOutput> outputPort;
    Random random = new SecureRandom();
    int estimatedArrivalTime = random.nextInt(5);

    public RequestPickup(PickupRepository pickupRepository, DroneRepository droneRepository, OutputPort<RequestPickupOutput> outputPort) {
        this.pickupRepository = pickupRepository;
        this.droneRepository = droneRepository;
        this.outputPort = outputPort;
    }

    @Override
    public void execute(RequestPickupInput input) {
        Optional<Drone> availableDrone = droneRepository.findAvailableDrone();
        if (availableDrone.isEmpty()) {
            throw new IllegalStateException("No available drones");
        }
        UUID droneId = availableDrone.get().getDroneId();

        Pickup newPickup = Pickup.create(
                droneId,
                input.getAccountId(),
                new java.util.Date(),
                input.getLocation(),
                PickupStatus.BUSY,
                input.getTrashType()
        );

        pickupRepository.save(newPickup);

        RequestPickupOutput output = new RequestPickupOutput(newPickup, droneId, estimatedArrivalTime);

        outputPort.present(output);
    }
}

