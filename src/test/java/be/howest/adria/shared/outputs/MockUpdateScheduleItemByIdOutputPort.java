package be.howest.adria.shared.outputs;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.pickupdrones.UpdateScheduleItemByIdOutput;

public class MockUpdateScheduleItemByIdOutputPort implements OutputPort<UpdateScheduleItemByIdOutput> {
    public UpdateScheduleItemByIdOutput output;

    @Override
    public void present(UpdateScheduleItemByIdOutput data) {
        output = data;
    }
}
