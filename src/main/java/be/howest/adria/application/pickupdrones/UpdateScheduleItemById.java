package be.howest.adria.application.pickupdrones;

import be.howest.adria.application.contracts.repositories.ScheduleItemRepository;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.ScheduleItem;

import java.util.NoSuchElementException;

public class UpdateScheduleItemById implements UseCase<UpdateScheduleItemByIdInput> {
    private final ScheduleItemRepository scheduleItemRepository;

    public UpdateScheduleItemById(ScheduleItemRepository scheduleItemRepository) {
        this.scheduleItemRepository = scheduleItemRepository;
    }

    @Override
    public void execute(UpdateScheduleItemByIdInput input) {
        ScheduleItem scheduleItem = scheduleItemRepository.byId(input.scheduleId)
                .orElseThrow(() -> new NoSuchElementException("ScheduleItem not found"));
        if(!scheduleItem.getAccountId().equals(input.adriaId)) throw new IllegalArgumentException("Schedule id mismatch");
        scheduleItem.setDisabled(input.disabled);
        scheduleItemRepository.save(scheduleItem);


    }
}