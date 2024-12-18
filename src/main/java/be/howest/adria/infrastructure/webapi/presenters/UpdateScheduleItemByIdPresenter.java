package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.pickupdrones.UpdateScheduleItemByIdOutput;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

public class UpdateScheduleItemByIdPresenter implements OutputPort<UpdateScheduleItemByIdOutput> {
    private final ResponseHandler<UpdateScheduleItemByIdOutput> responseHandler;

    public UpdateScheduleItemByIdPresenter(ResponseHandler<UpdateScheduleItemByIdOutput> responseHandler) {
        this.responseHandler = responseHandler;
    }

    @Override
    public void present(UpdateScheduleItemByIdOutput data) {
        responseHandler.handle(data);
    }
}
