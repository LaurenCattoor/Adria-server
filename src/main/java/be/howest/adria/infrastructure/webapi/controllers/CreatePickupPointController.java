package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.pickupdrones.CreatePickupPointInput;
import be.howest.adria.infrastructure.persistence.repositories.mappers.LocationMapper;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;
import io.vertx.core.json.JsonObject;

import java.util.UUID;

public class CreatePickupPointController implements Controller<Request> {
    private final UseCase<CreatePickupPointInput> createPickupPointInputUseCase;

    public CreatePickupPointController(UseCase<CreatePickupPointInput> createPickupPointInputUseCase) {
        this.createPickupPointInputUseCase = createPickupPointInputUseCase;
    }

    @Override
    public void handle(Request request) {
        createPickupPointInputUseCase.execute(convertToUseCaseInput(request));
    }

    private CreatePickupPointInput convertToUseCaseInput(Request request) {
        UUID adriaId = UUID.fromString(request.pathParam("adriaId"));
        String locationName = request.body().getString("locationName");

        JsonObject locationObject = request.body().getJsonObject("location");
        return new CreatePickupPointInput(adriaId, locationName, LocationMapper.fromJsonObj(locationObject));
    }
}
