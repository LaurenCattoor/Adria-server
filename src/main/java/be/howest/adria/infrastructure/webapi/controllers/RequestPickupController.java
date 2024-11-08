package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.pickupdrones.RequestPickup;
import be.howest.adria.application.pickupdrones.RequestPickupInput;
import be.howest.adria.domain.Location;
import be.howest.adria.domain.TrashType;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;
import java.util.UUID;

public class RequestPickupController implements Controller<Request> {

    private final RequestPickup requestPickupUseCase;

    public RequestPickupController(RequestPickup requestPickupUseCase) {
        this.requestPickupUseCase = requestPickupUseCase;
    }

    @Override public void handle(Request request) {
        UUID accountId = UUID.fromString(request.pathParam("accountId"));

        Location location = new Location(
                request.body().getDouble("latitude"),
                request.body().getDouble("longitude"),
                request.body().getDouble("height") );

        TrashType trashType = TrashType.valueOf(request.body().getString("trashType"));

        RequestPickupInput input = new RequestPickupInput(accountId, location, trashType);

        requestPickupUseCase.execute(input);
    }
}