package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.pickupdrones.CancelPickupOutput;

public class MockCancelPickupOutputPort implements OutputPort<CancelPickupOutput> {
    public CancelPickupOutput output;

    @Override
    public void present(CancelPickupOutput data) {
        output = data;
    }
}
