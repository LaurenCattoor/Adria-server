package be.howest.adria.application.pickupdrones;

import be.howest.adria.application.contracts.repositories.ScheduleItemRepository;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.ScheduleItem;

import java.util.List;

public class ScheduleItemsByUserId implements UseCase<ScheduleItemsByUserIdInput> {
    private final OutputPort<ScheduleItemsByUserIdOutput> outputPort;
    private final ScheduleItemRepository scheduleItemRepository;

    public ScheduleItemsByUserId(
            ScheduleItemRepository scheduleItemRepository,
            OutputPort<ScheduleItemsByUserIdOutput> outputPort) {
        this.outputPort = outputPort;
        this.scheduleItemRepository = scheduleItemRepository;
    }

    @Override
    public void execute(ScheduleItemsByUserIdInput input) {
        List<ScheduleItem> scheduleItems = scheduleItemRepository.byUserId(input.userId());
        outputPort.present(new ScheduleItemsByUserIdOutput(scheduleItems));
    }
}
