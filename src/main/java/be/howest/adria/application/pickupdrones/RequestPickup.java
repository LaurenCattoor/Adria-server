package be.howest.adria.application.pickupdrones;

import be.howest.adria.application.contracts.repositories.PickupRepository;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.*;

import java.security.SecureRandom;
import java.util.Random;
import java.util.UUID;

public class RequestPickup implements UseCase<RequestPickupInput> {

    private final PickupRepository pickupRepository;
    private final OutputPort<RequestPickupOutput> outputPort;
    Random random = new SecureRandom();
    int estimatedArrivalTime = random.nextInt(5);

    public RequestPickup(PickupRepository pickupRepository, OutputPort<RequestPickupOutput> outputPort) {
        this.pickupRepository = pickupRepository;
        this.outputPort = outputPort;
    }

    @Override
    public void execute(RequestPickupInput input) {
        UUID droneId = UUID.randomUUID();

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

