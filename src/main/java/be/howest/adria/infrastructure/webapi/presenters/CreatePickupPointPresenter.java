package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.pickupdrones.CreatePickupPointOutput;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

public class CreatePickupPointPresenter implements OutputPort<CreatePickupPointOutput> {
    private final ResponseHandler<CreatePickupPointOutput> responseHandler;

    public CreatePickupPointPresenter(ResponseHandler<CreatePickupPointOutput> responseHandler) {
        this.responseHandler = responseHandler;
    }

    @Override
    public void present(CreatePickupPointOutput data) {
        responseHandler.handle(data);
    }
}
