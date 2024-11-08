package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.pickupdrones.UpdateScheduleItemByIdInput;
import be.howest.adria.domain.DayOfTheWeek;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;
import be.howest.adria.domain.ScheduleFrequency;
import be.howest.adria.domain.TrashType;
import be.howest.adria.domain.ScheduleDate;

import java.util.UUID;

public class UpdateScheduleItemByIdController implements Controller<Request> {
    private final UseCase<UpdateScheduleItemByIdInput> updateScheduleItemByIdInputUseCase;

    public UpdateScheduleItemByIdController(UseCase<UpdateScheduleItemByIdInput> updateScheduleItemByIdInputUseCase){
        this.updateScheduleItemByIdInputUseCase = updateScheduleItemByIdInputUseCase;
    }


    @Override
    public void handle(Request request) {
        updateScheduleItemByIdInputUseCase.execute(convertToUseCaseInput(request));
    }

    private UpdateScheduleItemByIdInput convertToUseCaseInput(Request request) {
        UUID adriaId = UUID.fromString(request.pathParam("adria_id"));
        UUID scheduleId = UUID.fromString(request.pathParam("schedule_id"));
        ScheduleFrequency frequency = ScheduleFrequency.valueOf(request.body().getString("frequency"));
        TrashType trashType = TrashType.valueOf(request.body().getString("trashType"));
        DayOfTheWeek scheduleDay = DayOfTheWeek.valueOf(request.body().getJsonObject("scheduleDate").getString("scheduleDay"));
        long scheduleTime = request.body().getJsonObject("scheduleDate").getLong("scheduleTime");
        ScheduleDate scheduleDate = new ScheduleDate(scheduleDay, scheduleTime);
        return new UpdateScheduleItemByIdInput(adriaId, scheduleId, trashType, frequency, scheduleDate);
    }
}