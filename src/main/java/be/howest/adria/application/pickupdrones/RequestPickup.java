package be.howest.adria.application.pickupdrones;

import be.howest.adria.application.contracts.EventNotifier;
import be.howest.adria.application.contracts.repositories.AccountRepository;
import be.howest.adria.application.contracts.repositories.DroneRepository;
import be.howest.adria.application.contracts.repositories.PickupRepository;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.Account;
import be.howest.adria.domain.Drone;
import be.howest.adria.domain.Pickup;
import be.howest.adria.domain.PickupStatus;

import java.security.SecureRandom;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

public class RequestPickup implements UseCase<RequestPickupInput> {

    private static final Random random = new SecureRandom();

    private final AccountRepository accountRepository;
    private final PickupRepository pickupRepository;
    private final DroneRepository droneRepository;
    private final OutputPort<RequestPickupOutput> outputPort;
    private final EventNotifier eventNotifier;

    private final int estimatedArrivalTime = random.nextInt(5);

    public RequestPickup(AccountRepository accountRepository, PickupRepository pickupRepository, DroneRepository droneRepository, OutputPort<RequestPickupOutput> outputPort, EventNotifier eventNotifier) {
        this.accountRepository = accountRepository;
        this.pickupRepository = pickupRepository;
        this.droneRepository = droneRepository;
        this.outputPort = outputPort;
        this.eventNotifier = eventNotifier;
    }

    @Override
    public void execute(RequestPickupInput input) {
        Account account = accountRepository.byId(input.accountId)
                .orElseThrow(() -> new NoSuchElementException("Account with id " + input.accountId + " not found"));

        Optional<Drone> availableDrone = droneRepository.findAvailableDrone();
        if (availableDrone.isEmpty())
            throw new IllegalStateException("No available drones");

        UUID droneId = availableDrone.get().getDroneId();

        Pickup newPickup = Pickup.create(
                droneId,
                account.getAccountId(),
                new java.util.Date(),
                input.location,
                PickupStatus.BUSY,
                input.trashType
        );

        pickupRepository.save(newPickup);

        RequestPickupOutput output = new RequestPickupOutput(newPickup, estimatedArrivalTime);

        eventNotifier.publish("{\"title\":\"pick-up request\",\"message\":\"Pick-up successfully requested\"}");

        outputPort.present(output);
    }
}

