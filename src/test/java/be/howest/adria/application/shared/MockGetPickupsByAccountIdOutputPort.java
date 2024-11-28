package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.pickupdrones.GetPickupsByAccountIdOutput;

public class MockGetPickupsByAccountIdOutputPort implements OutputPort<GetPickupsByAccountIdOutput> {
    public GetPickupsByAccountIdOutput output;

    @Override
    public void present(GetPickupsByAccountIdOutput data) {
        output = data;
    }
}
