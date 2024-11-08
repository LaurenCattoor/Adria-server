package be.howest.adria.application.pickupdrones;

import be.howest.adria.application.contracts.repositories.ScheduleItemRepository;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.ScheduleItem;

public class CreateScheduleItem implements UseCase<CreateScheduleItemInput> {

    private final ScheduleItemRepository scheduleItemRepository;

    public CreateScheduleItem(
            ScheduleItemRepository scheduleItemRepository) {
        this.scheduleItemRepository = scheduleItemRepository;
    }

    @Override
    public void execute(CreateScheduleItemInput input) {

        ScheduleItem scheduleItem = ScheduleItem.create(input.scheduleId, input.adriaId, input.trashType, input.frequency, input.scheduleDate, input.lastScheduleDate, input.disabled);
        scheduleItemRepository.save(scheduleItem);
    }

}
