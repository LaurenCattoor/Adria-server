package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.pickupdrones.GetAllAssignedToPickUpDronesOutput;
import be.howest.adria.domain.Drone;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

import java.util.List;

public class GetAllAssignedToPickUpDronesPresenter implements OutputPort<GetAllAssignedToPickUpDronesOutput> {
    private final ResponseHandler<List<Drone>> responseHandler;

    public GetAllAssignedToPickUpDronesPresenter(ResponseHandler<List<Drone>> responseHandler) {
        this.responseHandler = responseHandler;
    }

    @Override
    public void present(GetAllAssignedToPickUpDronesOutput data) {
        responseHandler.handle(data.drones);
    }
}
