package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.pickupdrones.GetDroneLocationInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

import java.util.UUID;

public class GetDroneLocationController implements Controller<Request> {
    private final UseCase<GetDroneLocationInput> getDroneLocationInputUseCase;

    public GetDroneLocationController(UseCase<GetDroneLocationInput> getDroneLocationInputUseCase) {
        this.getDroneLocationInputUseCase = getDroneLocationInputUseCase;
    }

    @Override
    public void handle(Request request) {
        getDroneLocationInputUseCase.execute(convertToUseCaseInput(request));
    }

    private GetDroneLocationInput convertToUseCaseInput(Request request) {
        return new GetDroneLocationInput(
                UUID.fromString(request.pathParam("drone_id")),
                UUID.fromString(request.pathParam("adria_id"))
        );
    }
}
