package be.howest.adria.shared.outputs;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.pickupdrones.CreateScheduleItemOutput;

public class MockCreateScheduleItemOutputPort implements OutputPort<CreateScheduleItemOutput> {
    public CreateScheduleItemOutput output;

    @Override
    public void present(CreateScheduleItemOutput data) {
        output = data;
    }
}
