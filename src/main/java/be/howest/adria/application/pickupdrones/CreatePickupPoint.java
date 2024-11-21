package be.howest.adria.application.pickupdrones;

import be.howest.adria.application.contracts.repositories.PickupPointRepository;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.*;

import java.util.List;

public class CreatePickupPoint implements UseCase<CreatePickupPointInput> {

    private final PickupPointRepository pickupPointsRepository;

    public CreatePickupPoint(PickupPointRepository pickupPointsRepository) {
        this.pickupPointsRepository = pickupPointsRepository;
    }

    @Override
    public void execute(CreatePickupPointInput input) {
        List<PickupPoint>  pickupPoint = pickupPointsRepository.byAccountId(input.adriaId);
        if (pickupPoint.stream().anyMatch(pp -> pp.name().equals(input.locationName))) {
            throw new IllegalStateException("Pickup point with name " + input.locationName + " already exists.");
        }

        if (input.locationName == null || input.locationName.isEmpty()) {
            throw new IllegalArgumentException("Location name cannot be empty.");
        }

        PickupPoint newPickupPoint = PickupPoint.create(
                input.adriaId,
                input.locationName,
                new Location(
                        input.latitude,
                        input.longitude,
                        input.height
                )
        );

        pickupPointsRepository.save(newPickupPoint);
    }

}

