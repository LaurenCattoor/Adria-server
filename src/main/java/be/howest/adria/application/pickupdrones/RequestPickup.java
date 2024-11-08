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

    @Override public void execute(RequestPickupInput input) {
        // Step 1: Create a new Pickup instance
        Pickup newPickup = Pickup.create(
                UUID.randomUUID(),
                input.getAccountId(),
                new java.util.Date(),
                input.getLocation(),
                PickupStatus.BUSY,
                input.getTrashType()
        );
        // Step 2: Save the new pickup
        pickupRepository.save(newPickup);
        // Step 3: Prepare the output
        RequestPickupOutput output = new RequestPickupOutput(newPickup, null,0);
        // Step 4: Pass the output to the OutputPort
        outputPort.present(output); }
}

