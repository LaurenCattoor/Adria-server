package be.howest.adria.infrastructure.webapi.controllers;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.pickupdrones.GetAllAssignedToPickUpDronesInput;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.shared.Request;

import java.util.UUID;

public class GetAllAssignedToPickUpDronesController implements Controller<Request> {
    private final UseCase<GetAllAssignedToPickUpDronesInput> getAllAssignedToPickUpDronesUseCase;

    public GetAllAssignedToPickUpDronesController(UseCase<GetAllAssignedToPickUpDronesInput> getAllAssignedToPickUpDronesUseCase) {
        this.getAllAssignedToPickUpDronesUseCase = getAllAssignedToPickUpDronesUseCase;
    }

    @Override
    public void handle(Request request) {
        getAllAssignedToPickUpDronesUseCase.execute(convertToUseCaseInput(request));
    }

    private GetAllAssignedToPickUpDronesInput convertToUseCaseInput(Request request) {
        return new GetAllAssignedToPickUpDronesInput(UUID.fromString(request.pathParam("adria_id")));
    }
}
