package be.howest.adria.application.pickupdrones;

import be.howest.adria.application.contracts.repositories.AccountRepository;
import be.howest.adria.application.contracts.repositories.ScheduleItemRepository;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.Account;
import be.howest.adria.domain.ScheduleItem;

import java.util.List;
import java.util.NoSuchElementException;

public class ScheduleItemsByAccountId implements UseCase<ScheduleItemsByAccountIdInput> {
    private final OutputPort<ScheduleItemsByAccountIdOutput> outputPort;
    private final ScheduleItemRepository scheduleItemRepository;
    private final AccountRepository accountRepository;

    public ScheduleItemsByAccountId(
            ScheduleItemRepository scheduleItemRepository,
            AccountRepository accountRepository,
            OutputPort<ScheduleItemsByAccountIdOutput> outputPort
    ) {
        this.outputPort = outputPort;
        this.accountRepository = accountRepository;
        this.scheduleItemRepository = scheduleItemRepository;
    }

    @Override
    public void execute(ScheduleItemsByAccountIdInput input) {
        Account account = accountRepository.byId(input.accountId)
                .orElseThrow(() -> new NoSuchElementException("Account with id " + input.accountId + " not found"));
        List<ScheduleItem> scheduleItems = scheduleItemRepository.byAccountId(account.getAccountId());
        outputPort.present(new ScheduleItemsByAccountIdOutput(scheduleItems));
    }
}
