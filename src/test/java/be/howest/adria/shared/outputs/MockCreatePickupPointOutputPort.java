package be.howest.adria.shared.outputs;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.pickupdrones.CreatePickupPointOutput;

public class MockCreatePickupPointOutputPort implements OutputPort<CreatePickupPointOutput> {
    public CreatePickupPointOutput output;

    @Override
    public void present(CreatePickupPointOutput data) {
        output = data;
    }
}
