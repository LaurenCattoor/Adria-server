package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.pickupdrones.GetPickupsByAccountIdInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

import java.util.UUID;

public class GetPickupsByAccountIdController implements Controller<Request> {
    private final UseCase<GetPickupsByAccountIdInput> getPickupsByAccountIdInputUseCase;

    public GetPickupsByAccountIdController(UseCase<GetPickupsByAccountIdInput> getPickupsByAccountIdInputUseCase) {
        this.getPickupsByAccountIdInputUseCase = getPickupsByAccountIdInputUseCase;
    }

    @Override
    public void handle(Request request) {
        getPickupsByAccountIdInputUseCase.execute(convertToUseCaseInput(request));
    }

    private GetPickupsByAccountIdInput convertToUseCaseInput(Request request) {
        return new GetPickupsByAccountIdInput(
                UUID.fromString(request.pathParam("adria_id"))
        );
    }
}
