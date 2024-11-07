package be.howest.adria.domain;

import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class AccountTests {

    @Test
    void testCreateAccount() {
        UUID accountId = UUID.randomUUID();
        Subscription subscription = Subscription.create(UUID.randomUUID(), new Date(), 6, new Date());

        Account account = Account.create(accountId, "Adria", subscription);
        Account account1 = Account.create("Adria");
        Account account2 = Account.create("Adria", subscription);

        assertNotNull(account);
        assertNotNull(account1);
        assertNotNull(account2);
    }

    @Test
    void testGetAccountId(){
        UUID accountId = UUID.randomUUID();
        Subscription subscription = Subscription.create(UUID.randomUUID(), new Date(), 6, new Date());

        Account account = Account.create(accountId, "Adria", subscription);

        assertNotNull(account.getAccountId());
    }

    @Test
    void testGetName(){
        UUID accountId = UUID.randomUUID();
        Subscription subscription = Subscription.create(UUID.randomUUID(), new Date(), 6, new Date());

        Account account = Account.create(accountId, "Adria", subscription);

        assertEquals("Adria", account.getName());
    }

    @Test
    void testGetSubscription(){
        UUID accountId = UUID.randomUUID();
        Subscription subscription = Subscription.create(UUID.randomUUID(), new Date(), 6, new Date());

        Account account = Account.create(accountId, "Adria", subscription);

        assertEquals(subscription, account.getSubscription());
    }

    @Test
    void testSetSubscription(){
        UUID accountId = UUID.randomUUID();
        Subscription subscription = Subscription.create(UUID.randomUUID(), new Date(), 6, new Date());
        Subscription subscription2 = Subscription.create(UUID.randomUUID(), new Date(), 6, new Date());

        Account account = Account.create(accountId, "Adria", subscription);
        account.setSubscription(subscription2);

        assertEquals(subscription2, account.getSubscription());
    }
}
