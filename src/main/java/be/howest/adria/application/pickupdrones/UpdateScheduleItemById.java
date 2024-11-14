package be.howest.adria.application.pickupdrones;

import be.howest.adria.application.contracts.repositories.AccountRepository;
import be.howest.adria.application.contracts.repositories.ScheduleItemRepository;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.Account;
import be.howest.adria.domain.ScheduleItem;

import java.util.NoSuchElementException;

public class UpdateScheduleItemById implements UseCase<UpdateScheduleItemByIdInput> {
    private final ScheduleItemRepository scheduleItemRepository;
    private final AccountRepository accountRepository;

    public UpdateScheduleItemById(ScheduleItemRepository scheduleItemRepository, AccountRepository accountRepository) {
        this.scheduleItemRepository = scheduleItemRepository;
        this.accountRepository = accountRepository;
    }

    @Override
    public void execute(UpdateScheduleItemByIdInput input) {
        Account account = accountRepository.byId(input.adriaId)
                .orElseThrow(() -> new NoSuchElementException("Account with id " + input.adriaId + " not found"));
        ScheduleItem scheduleItem = scheduleItemRepository.byId(input.scheduleId)
                .orElseThrow(() -> new NoSuchElementException("ScheduleItem not found"));
        if(!scheduleItem.getAccountId().equals(account.getAccountId())) throw new IllegalArgumentException("Schedule id mismatch");
        scheduleItem.setDisabled(input.disabled);
        scheduleItemRepository.save(scheduleItem);


    }
}