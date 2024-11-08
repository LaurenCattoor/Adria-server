package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.pickupdrones.ScheduleItemsByAccountIdOutput;

public class MockScheduleItemsByAccountIdOutput implements OutputPort<ScheduleItemsByAccountIdOutput> {
    private ScheduleItemsByAccountIdOutput output;

    @Override
    public void present(ScheduleItemsByAccountIdOutput data) {
        output = data;
    }

    public ScheduleItemsByAccountIdOutput getOutput() {
        return output;
    }

    public void assertPresented(){
        if(output == null){
            throw new AssertionError("Output not present");
        }
    }
}
