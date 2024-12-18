package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.pickupdrones.UpdateDroneLocationInput;
import be.howest.adria.domain.enums.DroneStatus;
import be.howest.adria.infrastructure.persistence.repositories.mappers.LocationMapper;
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
        UUID droneId = UUID.fromString(request.pathParam("droneId"));

        JsonObject locationObject = request.body().getJsonObject("location");
        DroneStatus status = DroneStatus.fromString(request.body().getString("status"));

        updateDroneLocationUseCase.execute(
                new UpdateDroneLocationInput(droneId, LocationMapper.fromJsonObj(locationObject), status)
        );
    }
}
