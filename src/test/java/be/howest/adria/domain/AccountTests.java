package be.howest.adria.domain;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class AccountTests {

    @Test
    void testCreateAccount() {
        UUID accountId = UUID.randomUUID();

        Account account = Account.create(accountId, "Adria");
        Account account1 = Account.create("Adria");


        assertNotNull(account);
        assertNotNull(account1);
    }

    @Test
    void testGetAccountId(){
        UUID accountId = UUID.randomUUID();

        Account account = Account.create(accountId, "Adria");

        assertNotNull(account.getAccountId());
    }

    @Test
    void testGetName(){
        UUID accountId = UUID.randomUUID();

        Account account = Account.create(accountId, "Adria");

        assertEquals("Adria", account.getName());
    }

}
