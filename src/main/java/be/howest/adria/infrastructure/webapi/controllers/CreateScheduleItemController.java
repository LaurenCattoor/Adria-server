package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.pickupdrones.CreateScheduleItemInput;
import be.howest.adria.domain.ScheduleDate;
import be.howest.adria.domain.enums.ScheduleFrequency;
import be.howest.adria.domain.enums.TrashType;
import be.howest.adria.infrastructure.persistence.repositories.mappers.ScheduleDateMapper;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;
import io.vertx.core.json.JsonObject;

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
        UUID adriaId = UUID.fromString(request.pathParam("adriaId"));
        TrashType trashType = TrashType.fromString(request.body().getString("trashType"));
        ScheduleFrequency frequency = ScheduleFrequency.fromString(request.body().getString("frequency"));

        JsonObject scheduleDateJson = request.body().getJsonObject("scheduleDate");
        ScheduleDate scheduleDate = ScheduleDateMapper.fromJsonObj(scheduleDateJson);

        return new CreateScheduleItemInput(adriaId, trashType, frequency, scheduleDate);
    }
}