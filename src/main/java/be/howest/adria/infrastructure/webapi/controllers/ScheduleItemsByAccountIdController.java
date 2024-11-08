package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.pickupdrones.ScheduleItemsByAccountIdInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

import java.util.UUID;

public class ScheduleItemsByAccountIdController implements Controller<Request> {
    private final UseCase<ScheduleItemsByAccountIdInput> scheduleItemsByAccountIdUseCase;

    public ScheduleItemsByAccountIdController(UseCase<ScheduleItemsByAccountIdInput> scheduleItemsByAccountIdUseCase) {
        this.scheduleItemsByAccountIdUseCase = scheduleItemsByAccountIdUseCase;
    }

    @Override
    public void handle(Request request) {
        scheduleItemsByAccountIdUseCase.execute(convertToUseCaseInput(request));
    }

    private ScheduleItemsByAccountIdInput convertToUseCaseInput(Request request) {
        return new ScheduleItemsByAccountIdInput(UUID.fromString(request.pathParam("adria_id")));
    }
}