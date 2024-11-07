package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.pickupdrones.ScheduleItemsByAccountIdOutput;
import be.howest.adria.domain.ScheduleItem;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

import java.util.List;

public class ScheduleItemsByAccountIdPresenter implements OutputPort<ScheduleItemsByAccountIdOutput> {
    private final ResponseHandler<List<ScheduleItem>> responseHandler;

    public ScheduleItemsByAccountIdPresenter(ResponseHandler<List<ScheduleItem>> responseHandler){
        this.responseHandler = responseHandler;
    }

    @Override
    public void present(ScheduleItemsByAccountIdOutput data) {
        responseHandler.handle(data.scheduleItems);
    }
}