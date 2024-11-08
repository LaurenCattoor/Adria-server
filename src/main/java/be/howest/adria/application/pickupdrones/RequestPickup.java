package be.howest.adria.application.pickupdrones;

import be.howest.adria.application.contracts.repositories.DroneRepository;
import be.howest.adria.application.contracts.repositories.PickupRepository;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.*;
import java.util.Optional;
import java.util.UUID;

public class RequestPickup implements UseCase<RequestPickupInput> {

    private final DroneRepository droneRepository;
    private final PickupRepository pickupRepository;
    private final OutputPort<RequestPickupOutput> outputPort;

    public RequestPickup(DroneRepository droneRepository, PickupRepository pickupRepository, OutputPort<RequestPickupOutput> outputPort) {
        this.droneRepository = droneRepository;
        this.pickupRepository = pickupRepository;
        this.outputPort = outputPort;
    }

    @Override
    public void execute(RequestPickupInput input) {
        Optional<Drone> availableDrone = droneRepository.findAvailableDrone();
        if (availableDrone.isEmpty()) {
            throw new IllegalStateException("No available drones for pickup.");
        }
        Drone drone = availableDrone.get();


        Pickup newPickup = Pickup.create(
                UUID.randomUUID(),
                input.getAccountId(),
                new java.util.Date(),
                input.getLocation(),
                PickupStatus.BUSY,
                input.getTrashType()
        );

        drone.setDroneStatus(DroneStatus.BUSY);

        // Save the updated drone and the new pickup
        droneRepository.save(drone);
        pickupRepository.save(newPickup);

        int estimatedArrivalTime = 60 + (int) (Math.random() * 121);

        // Prepare the output
        RequestPickupOutput output = new RequestPickupOutput(newPickup, drone, estimatedArrivalTime);

        // Pass the output to the OutputPort
        outputPort.present(output);
    }
}

