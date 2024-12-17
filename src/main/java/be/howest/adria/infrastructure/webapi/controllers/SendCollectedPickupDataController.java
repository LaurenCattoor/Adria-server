package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.pickupdrones.SendCollectedPickupDataInput;
import be.howest.adria.domain.enums.DroneStatus;
import be.howest.adria.infrastructure.persistence.repositories.mappers.LocationMapper;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;
import io.vertx.core.json.JsonObject;

import java.util.UUID;

public class SendCollectedPickupDataController implements Controller<Request> {
    private final UseCase<SendCollectedPickupDataInput> sendCollectedPickupDataUseCase;

    public SendCollectedPickupDataController(UseCase<SendCollectedPickupDataInput> sendCollectedPickupDataUseCase) {
        this.sendCollectedPickupDataUseCase = sendCollectedPickupDataUseCase;
    }

    @Override
    public void handle(Request request) {
        sendCollectedPickupDataUseCase.execute(convertToUseCaseInput(request));
    }

    private SendCollectedPickupDataInput convertToUseCaseInput(Request request) {
        UUID droneId = UUID.fromString(request.pathParam("droneId"));
        float weight = request.body().getFloat("weight");
        DroneStatus droneStatus = DroneStatus.fromString(request.body().getString("status"));
        JsonObject locationObject = request.body().getJsonObject("location");

        return new SendCollectedPickupDataInput(
                droneId,
                weight,
                droneStatus,
                LocationMapper.fromJsonObj(locationObject)
        );
    }
}
