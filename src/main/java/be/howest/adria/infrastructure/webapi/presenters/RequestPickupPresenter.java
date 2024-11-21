package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.pickupdrones.RequestPickupOutput;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

public class RequestPickupPresenter implements OutputPort<RequestPickupOutput> {
    private final ResponseHandler<RequestPickupOutput> responseHandler;

    public RequestPickupPresenter(ResponseHandler<RequestPickupOutput> responseHandler) {
        this.responseHandler = responseHandler;
    }

    @Override
    public void present(RequestPickupOutput output) {
        responseHandler.handle(output);
    }
}
