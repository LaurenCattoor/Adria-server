package be.howest.adria.application.pickupdrones;

import be.howest.adria.application.contracts.repositories.DroneRepository;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.Drone;

import java.util.Optional;

public class GetDroneLocation implements UseCase<GetDroneLocationInput> {
    private final DroneRepository droneRepository;
    private final OutputPort<GetDroneLocationOutput> outputPort;

    public GetDroneLocation(
            DroneRepository droneRepository,
            OutputPort<GetDroneLocationOutput> outputPort) {
        this.droneRepository = droneRepository;
        this.outputPort = outputPort;
    }

    @Override
    public void execute(GetDroneLocationInput input) {
        Optional<Drone> drone = droneRepository.byId(input.droneId);
        if (drone.isEmpty()) {
            throw new IllegalArgumentException("Drone not found");
        }

        outputPort.present(new GetDroneLocationOutput(drone.get().getCurrentLocation()));
    }
}
