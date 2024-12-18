package be.howest.adria.application.pickupdrones;

import be.howest.adria.application.contracts.repositories.AccountRepository;
import be.howest.adria.application.contracts.repositories.ScheduleItemRepository;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.Account;
import be.howest.adria.domain.ScheduleItem;

import java.util.NoSuchElementException;
import java.util.Optional;

public class CreateScheduleItem implements UseCase<CreateScheduleItemInput> {

    private final ScheduleItemRepository scheduleItemRepository;
    private final AccountRepository accountRepository;
    private final OutputPort<CreateScheduleItemOutput> outputPort;

    public CreateScheduleItem(
            ScheduleItemRepository scheduleItemRepository,
            AccountRepository accountRepository,
            OutputPort<CreateScheduleItemOutput> outputPort
    ) {
        this.scheduleItemRepository = scheduleItemRepository;
        this.accountRepository = accountRepository;
        this.outputPort = outputPort;
    }

    @Override
    public void execute(CreateScheduleItemInput input) {
        Account account = accountRepository.byId(input.adriaId)
                .orElseThrow(() -> new NoSuchElementException("Account with id " + input.adriaId + " not found"));
        Optional<ScheduleItem> item = scheduleItemRepository.byId(input.scheduleId);
        if (item.isPresent())
            throw new IllegalStateException("Schedule item with id " + input.scheduleId + " already exists");

        ScheduleItem scheduleItem = ScheduleItem.create(input.scheduleId, account.getAccountId(), input.trashType, input.frequency, input.scheduleDate, input.lastScheduleDate, input.disabled);
        scheduleItemRepository.save(scheduleItem);
        outputPort.present(new CreateScheduleItemOutput("Your schedule was created successfully!"));
    }
}
