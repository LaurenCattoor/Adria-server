package be.howest.adria.domain;

import java.util.UUID;

public class Account {
    private final UUID accountId;
    private final String name;

    public static Account create(String name){
        return create(UUID.randomUUID(), name);
    }

    public static Account create(UUID accountId, String name) {
        // Validation...
        return new Account(accountId, name);
    }

    private Account(UUID accountId, String name) {
        this.name = name;
        this.accountId = accountId;
    }

    public UUID getAccountId(){
        return accountId;
    }

    public String getName(){
        return name;
    }

    @Override
    public String toString() {
        return "Account{" +
                "accountId=" + accountId +
                ", name='" + name + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Account account = (Account) obj;
        return accountId.equals(account.accountId);
    }

    @Override
    public int hashCode() {
        return accountId.hashCode();
    }
}
