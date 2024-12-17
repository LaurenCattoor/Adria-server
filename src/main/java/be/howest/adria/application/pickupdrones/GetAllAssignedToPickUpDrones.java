package be.howest.adria.application.pickupdrones;

import be.howest.adria.application.contracts.repositories.DroneRepository;
import be.howest.adria.application.contracts.repositories.PickupRepository;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.Drone;
import be.howest.adria.domain.Pickup;
import be.howest.adria.domain.enums.PickupStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GetAllAssignedToPickUpDrones implements UseCase<GetAllAssignedToPickUpDronesInput> {
    private final PickupRepository pickupRepository;
    private final DroneRepository droneRepository;
    private final OutputPort<GetAllAssignedToPickUpDronesOutput> outputPort;

    public GetAllAssignedToPickUpDrones(
            PickupRepository pickupRepository,
            DroneRepository droneRepository,
            OutputPort<GetAllAssignedToPickUpDronesOutput> outputPort) {
        this.outputPort = outputPort;
        this.pickupRepository = pickupRepository;
        this.droneRepository = droneRepository;
    }

    @Override
    public void execute(GetAllAssignedToPickUpDronesInput input) {
        List<Pickup> pickups = pickupRepository.byAccountIdAndStatus(input.accountId, PickupStatus.BUSY);
        List<Drone> drones = new ArrayList<>();
        for (Pickup pickup : pickups) {
            Optional<Drone> drone = droneRepository.byId(pickup.getDroneId());
            drone.ifPresent(drones::add);
        }
        outputPort.present(new GetAllAssignedToPickUpDronesOutput(drones));
    }
}
