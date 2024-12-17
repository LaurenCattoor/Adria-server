package be.howest.adria.application.pickupdrones;

import be.howest.adria.application.contracts.repositories.AccountRepository;
import be.howest.adria.application.contracts.repositories.PickupRepository;
import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.domain.Account;
import be.howest.adria.domain.Pickup;
import be.howest.adria.domain.enums.PickupStatus;

import java.util.List;
import java.util.NoSuchElementException;

public class CancelPickup implements UseCase<CancelPickupInput> {

    private final AccountRepository accountRepository;
    private final PickupRepository pickupsRepository;
    private final OutputPort<CancelPickupOutput> outputPort;

    public CancelPickup(
            AccountRepository accountRepository,
            PickupRepository pickupsRepository,
            OutputPort<CancelPickupOutput> outputPort
    ) {
        this.accountRepository = accountRepository;
        this.pickupsRepository = pickupsRepository;
        this.outputPort = outputPort;
    }

    @Override
    public void execute(CancelPickupInput input) {
        Account account = accountRepository.byId(input.adriaId)
                .orElseThrow(() -> new NoSuchElementException("Account with ID " + input.adriaId + " not found"));

        List<Pickup> pickups = pickupsRepository.byAccountId(account.getAccountId());

        if (pickups.isEmpty())
            throw new NoSuchElementException("No pickups found for account with ID " + input.adriaId);

        Pickup pickup = pickups.stream()
                .filter(p -> p.getStatus() == PickupStatus.SCHEDULED ||
                             p.getStatus() == PickupStatus.BUSY
               ).findFirst()
                .orElseThrow(() -> new NoSuchElementException("No scheduled or busy pickups found for account with ID " + input.adriaId));

        pickup.setPickupStatus(PickupStatus.CANCELED);

        pickupsRepository.save(pickup);

        outputPort.present(
                new CancelPickupOutput("Your pickup was cancelled successfully!")
        );
    }
}
