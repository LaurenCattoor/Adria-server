package be.howest.adria.shared.outputs;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.pickupdrones.ScheduleItemsByAccountIdOutput;

public class MockScheduleItemsByAccountIdOutputPort implements OutputPort<ScheduleItemsByAccountIdOutput> {
    public ScheduleItemsByAccountIdOutput output;

    @Override
    public void present(ScheduleItemsByAccountIdOutput data) {
        output = data;
    }

    public void assertPresented() {
        if (output == null) {
            throw new AssertionError("Output not present");
        }
    }
}
