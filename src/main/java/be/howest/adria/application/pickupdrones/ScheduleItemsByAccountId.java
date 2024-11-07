package be.howest.adria.application.pickupdrones;

import be.howest.adria.application.contracts.repositories.ScheduleItemRepository;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.ScheduleItem;

import java.util.List;

public class ScheduleItemsByAccountId implements UseCase<ScheduleItemsByAccountIdInput> {
    private final OutputPort<ScheduleItemsByAccountIdOutput> outputPort;
    private final ScheduleItemRepository scheduleItemRepository;

    public ScheduleItemsByAccountId(
            ScheduleItemRepository scheduleItemRepository,
            OutputPort<ScheduleItemsByAccountIdOutput> outputPort) {
        this.outputPort = outputPort;
        this.scheduleItemRepository = scheduleItemRepository;
    }

    @Override
    public void execute(ScheduleItemsByAccountIdInput input) {
        List<ScheduleItem> scheduleItems = scheduleItemRepository.byAccountId(input.accountId);
        outputPort.present(new ScheduleItemsByAccountIdOutput(scheduleItems));
    }
}
