package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.pickupdrones.CancelPickupInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

import java.util.UUID;

public class CancelPickupController implements Controller<Request> {
    private final UseCase<CancelPickupInput> cancelPickupInputUseCase;

    public CancelPickupController(UseCase<CancelPickupInput> cancelPickupInputUseCase) {
        this.cancelPickupInputUseCase = cancelPickupInputUseCase;
    }

    @Override
    public void handle(Request request) {
        cancelPickupInputUseCase.execute(convertToUseCaseInput(request));
    }

    private CancelPickupInput convertToUseCaseInput(Request request) {
        UUID adriaId = UUID.fromString(request.pathParam("adria_id"));

        return new CancelPickupInput(adriaId);
    }
}
