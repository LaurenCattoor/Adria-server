package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.pickupdrones.ScheduleItemsByUserIdInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

import java.util.UUID;

public class ScheduleItemsByUserIdController implements Controller<Request> {
    private final UseCase<ScheduleItemsByUserIdInput> scheduleItemsByUserIdUseCase;

    public ScheduleItemsByUserIdController(UseCase<ScheduleItemsByUserIdInput> scheduleItemsByUserIdUseCase) {
        this.scheduleItemsByUserIdUseCase = scheduleItemsByUserIdUseCase;
    }

    @Override
    public void handle(Request request) {
        scheduleItemsByUserIdUseCase.execute(convertToUseCaseInput(request));
    }

    private ScheduleItemsByUserIdInput convertToUseCaseInput(Request request) {
        return new ScheduleItemsByUserIdInput(UUID.fromString(request.pathParam("adria_id")));
    }
}