package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.pickupdrones.CreateScheduleItemOutput;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

public class CreateScheduleItemPresenter implements OutputPort<CreateScheduleItemOutput> {
    private final ResponseHandler<CreateScheduleItemOutput> responseHandler;

    public CreateScheduleItemPresenter(ResponseHandler<CreateScheduleItemOutput> responseHandler) {
        this.responseHandler = responseHandler;
    }

    @Override
    public void present(CreateScheduleItemOutput data) {
        responseHandler.handle(data);
    }
}
