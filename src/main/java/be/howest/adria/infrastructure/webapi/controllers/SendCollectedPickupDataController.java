package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.pickupdrones.SendCollectedPickupDataInput;
import be.howest.adria.domain.DroneStatus;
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
        UUID droneId = UUID.fromString(request.pathParam("drone_id"));
        float weight = request.body().getFloat("weight");
        DroneStatus droneStatus = DroneStatus.fromString(request.body().getString("status"));

        JsonObject locationObject = request.body().getJsonObject("location");
        double latitude = locationObject.getDouble("latitude");
        double longitude = locationObject.getDouble("longitude");
        double height = locationObject.getDouble("height");

        return new SendCollectedPickupDataInput(
                droneId,
                weight,
                droneStatus,
                latitude,
                longitude,
                height
        );
    }
}
