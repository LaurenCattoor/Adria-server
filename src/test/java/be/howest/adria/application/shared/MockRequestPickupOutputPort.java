package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.pickupdrones.RequestPickupOutput;

public class MockRequestPickupOutputPort implements OutputPort<RequestPickupOutput> {
    public RequestPickupOutput output;

    @Override
    public void present(RequestPickupOutput data) {
        output = data;
    }
}
