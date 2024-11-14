package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.pickupdrones.GetDroneLocationOutput;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

public class GetDroneLocationPresenter implements OutputPort<GetDroneLocationOutput> {
    private final ResponseHandler<GetDroneLocationOutput> responseHandler;

    public GetDroneLocationPresenter(ResponseHandler<GetDroneLocationOutput> responseHandler) {
        this.responseHandler = responseHandler;
    }

    @Override
    public void present(GetDroneLocationOutput data) {
        responseHandler.handle(data);
    }
}
