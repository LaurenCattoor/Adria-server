package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.pickupdrones.RequestPickup;
import be.howest.adria.application.pickupdrones.RequestPickupInput;
import be.howest.adria.domain.Location;
import be.howest.adria.domain.TrashType;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;
import io.vertx.core.json.JsonObject;

import java.util.UUID;

public class RequestPickupController implements Controller<Request> {

    private final RequestPickup requestPickupUseCase;

    public RequestPickupController(RequestPickup requestPickupUseCase) {
        this.requestPickupUseCase = requestPickupUseCase;
    }

    @Override
    public void handle(Request request) {
        try {
            JsonObject body = request.body();
            String accountIdParam = body.getString("adriaId");
            JsonObject locationParam = body.getJsonObject("location");
            String trashTypeParam = body.getString("trashType");

            if (accountIdParam == null || locationParam == null || trashTypeParam == null) {
                throw new IllegalArgumentException("Missing required request parameters");
            }

            UUID accountId = UUID.fromString(accountIdParam);
            double latitude = locationParam.getDouble("latitude");
            double longitude = locationParam.getDouble("longitude");
            double height = locationParam.getDouble("height");
            TrashType trashType = TrashType.valueOf(trashTypeParam);

            Location location = new Location(latitude, longitude, height);
            UUID pickup_id = UUID.randomUUID();
            RequestPickupInput input = new RequestPickupInput(pickup_id, accountId, location, trashType);

            requestPickupUseCase.execute(input);

        } catch (NullPointerException | IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid or missing request parameters", e);
        }
    }

}