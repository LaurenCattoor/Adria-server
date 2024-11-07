package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.pickupdrones.UpdateDroneLocationInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

import java.util.UUID;

public class UpdateDroneLocationController implements Controller<Request> {
    private final UseCase<UpdateDroneLocationInput> updateDroneLocationUseCase;

    public UpdateDroneLocationController(UseCase<UpdateDroneLocationInput> updateDroneLocationUseCase) {
        this.updateDroneLocationUseCase = updateDroneLocationUseCase;
    }

    public void handle(Request request) {
        UUID todoListId = UUID.fromString(request.pathParam("droneId"));
        double latitude = request.body().getDouble("latitude");
        double longitude = request.body().getDouble("longitude");
        double height = request.body().getDouble("height");

        updateDroneLocationUseCase.execute(
                new UpdateDroneLocationInput(todoListId, latitude, longitude, height)
        );
    }
}
