package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.repositories.AccountRepository;
import be.howest.adria.domain.Account;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class MockAccountRepository implements AccountRepository {
    private final List<Account> accounts = new ArrayList<>();

    @Override
    public Optional<Account> byId(UUID accountId) {
        return accounts.stream()
                .filter(account -> account.getAccountId().equals(accountId))
                .findFirst();
    }

    @Override
    public void save(Account account) {
        if (accounts.contains(account)) {
            throw new IllegalArgumentException("Account already exists");
        }
        accounts.add(account);
    }
}
