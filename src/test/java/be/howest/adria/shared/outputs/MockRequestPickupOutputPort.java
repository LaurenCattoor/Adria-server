package be.howest.adria.shared.outputs;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.pickupdrones.RequestPickupOutput;

public class MockRequestPickupOutputPort implements OutputPort<RequestPickupOutput> {
    public RequestPickupOutput output;

    @Override
    public void present(RequestPickupOutput data) {
        output = data;
    }
}
