package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.pickupdrones.GetDroneLocationOutput;

public class MockGetDroneLocationOutputPort implements OutputPort<GetDroneLocationOutput> {
    public GetDroneLocationOutput output;

    @Override
    public void present(GetDroneLocationOutput data) {
        output = data;
    }
}
