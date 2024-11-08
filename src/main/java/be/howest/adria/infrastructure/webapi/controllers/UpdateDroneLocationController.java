package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.pickupdrones.UpdateDroneLocationInput;
import be.howest.adria.domain.DroneStatus;
import be.howest.adria.domain.exceptions.DroneException;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;
import io.vertx.core.json.JsonObject;

import java.util.UUID;

public class UpdateDroneLocationController implements Controller<Request> {
    private final UseCase<UpdateDroneLocationInput> updateDroneLocationUseCase;

    public UpdateDroneLocationController(UseCase<UpdateDroneLocationInput> updateDroneLocationUseCase) {
        this.updateDroneLocationUseCase = updateDroneLocationUseCase;
    }

    public void handle(Request request) {
        UUID todoListId = UUID.fromString(request.pathParam("droneId"));

        JsonObject locationObject = request.body().getJsonObject("location");
        double latitude = locationObject.getDouble("latitude");
        double longitude = locationObject.getDouble("longitude");
        double height = locationObject.getDouble("height");

        String statusStr = request.body().getString("status");
        if (!DroneStatus.isValid(statusStr)) {
            throw new DroneException("Invalid drone status.");
        }

        DroneStatus status = DroneStatus.valueOf(statusStr);

        updateDroneLocationUseCase.execute(
                new UpdateDroneLocationInput(todoListId, latitude, longitude, height, status)
        );
    }
}
