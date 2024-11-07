package be.howest.adria.application.contracts.repositories;

import be.howest.adria.domain.Account;

import java.util.Optional;
import java.util.UUID;

public interface AccountRepository {

    Optional<Account> byId(UUID accountId);

    void save(Account account);
}
