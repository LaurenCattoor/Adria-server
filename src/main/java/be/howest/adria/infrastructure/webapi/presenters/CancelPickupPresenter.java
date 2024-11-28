package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.pickupdrones.CancelPickupOutput;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

public class CancelPickupPresenter implements OutputPort<CancelPickupOutput> {
    private final ResponseHandler<CancelPickupOutput> responseHandler;

    public CancelPickupPresenter(ResponseHandler<CancelPickupOutput> responseHandler) {
        this.responseHandler = responseHandler;
    }

    @Override
    public void present(CancelPickupOutput data) {
        responseHandler.handle(data);
    }
}
