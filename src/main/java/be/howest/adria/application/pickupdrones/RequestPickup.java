package be.howest.adria.application.pickupdrones;

import be.howest.adria.application.contracts.repositories.DroneRepository;
import be.howest.adria.application.contracts.repositories.PickupRepository;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.*;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

public class RequestPickup implements UseCase<RequestPickupInput> {

    private final DroneRepository droneRepository;
    private final PickupRepository pickupRepository;
    private final OutputPort<RequestPickupOutput> outputPort;
    Random random = new Random();
    int estimatedArrivalTime = random.nextInt(5);

    public RequestPickup(DroneRepository droneRepository, PickupRepository pickupRepository, OutputPort<RequestPickupOutput> outputPort) {
        this.droneRepository = droneRepository;
        this.pickupRepository = pickupRepository;
        this.outputPort = outputPort;
    }

    @Override public void execute(RequestPickupInput input) {
        Pickup newPickup = Pickup.create(
                UUID.randomUUID(),
                input.getAccountId(),
                new java.util.Date(),
                input.getLocation(),
                PickupStatus.BUSY,
                input.getTrashType()
        );

        pickupRepository.save(newPickup);

        UUID drone_id = UUID.randomUUID();
        RequestPickupOutput output = new RequestPickupOutput(newPickup, drone_id, estimatedArrivalTime);

        outputPort.present(output); }
}

