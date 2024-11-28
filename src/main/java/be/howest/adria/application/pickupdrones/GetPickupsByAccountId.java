package be.howest.adria.application.pickupdrones;

import be.howest.adria.application.contracts.repositories.AccountRepository;
import be.howest.adria.application.contracts.repositories.PickupRepository;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.Account;
import be.howest.adria.domain.Pickup;

import java.util.List;
import java.util.NoSuchElementException;

public class GetPickupsByAccountId implements UseCase<GetPickupsByAccountIdInput> {
    private final PickupRepository pickupRepository;
    private final AccountRepository accountRepository;
    private final OutputPort<GetPickupsByAccountIdOutput> outputPort;

    public GetPickupsByAccountId(
            AccountRepository accountRepository,
            PickupRepository pickupRepository,
            OutputPort<GetPickupsByAccountIdOutput> outputPort) {
        this.accountRepository = accountRepository;
        this.pickupRepository = pickupRepository;
        this.outputPort = outputPort;
    }

    @Override
    public void execute(GetPickupsByAccountIdInput input) {
        Account account = accountRepository.byId(input.accountId)
                .orElseThrow(() -> new NoSuchElementException("Account with id " + input.accountId + " not found"));
        List<Pickup> pickups = pickupRepository.byAccountId(account.getAccountId());

        outputPort.present(new GetPickupsByAccountIdOutput(pickups));
    }
}
