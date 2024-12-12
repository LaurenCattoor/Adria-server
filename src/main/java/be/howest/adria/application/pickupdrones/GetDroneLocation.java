package be.howest.adria.application.pickupdrones;

import be.howest.adria.application.contracts.repositories.DroneRepository;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.Drone;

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
        Drone drone = droneRepository.byId(input.droneId)
                .orElseThrow(() -> new IllegalArgumentException("Drone not found"));

        if (drone.getCurrentLocation() == null)
            throw new IllegalStateException("Current drone's location is not available at the moment.");

        outputPort.present(new GetDroneLocationOutput(drone.getCurrentLocation()));
    }
}
