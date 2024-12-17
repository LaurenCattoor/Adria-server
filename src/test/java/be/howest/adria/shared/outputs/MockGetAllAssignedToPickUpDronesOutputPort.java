package be.howest.adria.shared.outputs;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.pickupdrones.GetAllAssignedToPickUpDronesOutput;

public class MockGetAllAssignedToPickUpDronesOutputPort implements OutputPort<GetAllAssignedToPickUpDronesOutput> {
    public GetAllAssignedToPickUpDronesOutput output;

    @Override
    public void present(GetAllAssignedToPickUpDronesOutput data) {
        output = data;
    }
}
