package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.pickupdrones.ScheduleItemsByUserIdOutput;
import be.howest.adria.domain.ScheduleItem;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

import java.util.List;

public class ScheduleItemsByUserIdPresenter implements OutputPort<ScheduleItemsByUserIdOutput> {
    private final ResponseHandler<List<ScheduleItem>> responseHandler;

    public ScheduleItemsByUserIdPresenter(ResponseHandler<List<ScheduleItem>> responseHandler){
        this.responseHandler = responseHandler;
    }

    @Override
    public void present(ScheduleItemsByUserIdOutput data) {
        responseHandler.handle(data.scheduleItems);
    }
}