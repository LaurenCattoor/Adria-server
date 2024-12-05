package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.pickupdrones.CreateScheduleItemInput;
import be.howest.adria.domain.DayOfTheWeek;
import be.howest.adria.domain.ScheduleDate;
import be.howest.adria.domain.ScheduleFrequency;
import be.howest.adria.domain.TrashType;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

import java.util.UUID;

public class CreateScheduleItemController implements Controller<Request> {
    private final UseCase<CreateScheduleItemInput> createScheduleItemInputUseCase;

    public CreateScheduleItemController(UseCase<CreateScheduleItemInput> createScheduleItemInputUseCase) {
        this.createScheduleItemInputUseCase = createScheduleItemInputUseCase;
    }

    @Override
    public void handle(Request request) {
        createScheduleItemInputUseCase.execute(convertToUseCaseInput(request));
    }

    private CreateScheduleItemInput convertToUseCaseInput(Request request) {
        UUID adriaId = UUID.fromString(request.pathParam("adria_id"));
        TrashType trashType = TrashType.fromString(request.body().getString("trashType"));
        ScheduleFrequency frequency = ScheduleFrequency.fromString(request.body().getString("frequency"));
        DayOfTheWeek scheduleDay = DayOfTheWeek.fromString(request.body().getJsonObject("scheduleDate").getString("scheduleDay"));
        long scheduleTime = request.body().getJsonObject("scheduleDate").getLong("scheduleTime");
        ScheduleDate scheduleDate = new ScheduleDate(scheduleDay, scheduleTime);
        return new CreateScheduleItemInput(adriaId, trashType, frequency, scheduleDate);
    }
}