package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.pickupdrones.GetPickupsByAccountIdOutput;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

public class GetPickupsByAccountIdPresenter implements OutputPort<GetPickupsByAccountIdOutput> {
    private final ResponseHandler<GetPickupsByAccountIdOutput> responseHandler;

    public GetPickupsByAccountIdPresenter(ResponseHandler<GetPickupsByAccountIdOutput> responseHandler) {
        this.responseHandler = responseHandler;
    }

    @Override
    public void present(GetPickupsByAccountIdOutput data) {
        responseHandler.handle(data);
    }
}
