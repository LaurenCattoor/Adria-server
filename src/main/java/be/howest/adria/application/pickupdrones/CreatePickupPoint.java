package be.howest.adria.application.pickupdrones;

import be.howest.adria.application.contracts.repositories.PickupPointRepository;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.PickupPoint;

import java.util.List;

public class CreatePickupPoint implements UseCase<CreatePickupPointInput> {

    private final PickupPointRepository pickupPointsRepository;
    private final OutputPort<CreatePickupPointOutput> outputPort;

    public CreatePickupPoint(
            PickupPointRepository pickupPointsRepository,
            OutputPort<CreatePickupPointOutput> outputPort
    ) {
        this.pickupPointsRepository = pickupPointsRepository;
        this.outputPort = outputPort;
    }

    @Override
    public void execute(CreatePickupPointInput input) {
        List<PickupPoint> pickupPoint = pickupPointsRepository.byAccountId(input.adriaId);
        if (pickupPoint.stream().anyMatch(pp -> pp.name().equals(input.locationName))) {
            throw new IllegalStateException("Pickup point with name '" + input.locationName + "' already exists.");
        }

        if (input.locationName == null || input.locationName.isEmpty()) {
            throw new IllegalArgumentException("Location name cannot be empty.");
        }

        PickupPoint newPickupPoint = PickupPoint.create(
                input.adriaId,
                input.locationName,
                input.location
        );

        pickupPointsRepository.save(newPickupPoint);

        outputPort.present(new CreatePickupPointOutput("Your pickup point was created successfully!"));
    }
}

