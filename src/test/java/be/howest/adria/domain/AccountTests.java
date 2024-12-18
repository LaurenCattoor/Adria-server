package be.howest.adria.domain;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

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

    @Test
    void testAccountEquality_success(){
        UUID accountId = UUID.randomUUID();

        Account account = Account.create(accountId, "Adria");
        Account account1 = Account.create(accountId, "Adria");

        assertEquals(account, account1);
        assertEquals(account.hashCode(), account1.hashCode());
    }

    @Test
    void testAccountEquality_failure(){
        UUID accountId = UUID.randomUUID();

        Account account = Account.create(accountId, "Adria");
        Account account1 = Account.create("Adria");

        assertNotEquals(account, account1);
        assertNotEquals(account.hashCode(), account1.hashCode());
    }

    @Test
    void testEqualsWithSameObject() {
        UUID accountId = UUID.randomUUID();
        Account account = Account.create(accountId, "Adria");

        boolean equals = account.equals(account);
        assertTrue(equals);
    }

    @Test
    void testEqualsWithNull() {
        UUID accountId = UUID.randomUUID();
        Account account = Account.create(accountId, "Adria");

        boolean equals = account.equals(null);
        assertFalse(equals);
    }

    @Test
    void testHashCodeConsistency() {
        UUID accountId = UUID.randomUUID();
        Account account = Account.create(accountId, "Adria");

        int initialHashCode = account.hashCode();
        assertEquals(initialHashCode, account.hashCode());
    }

    @Test
    void testAccountToString() {
        UUID accountId = UUID.randomUUID();
        Account account = Account.create(accountId, "Adria");

        String expectedResult = String.format("Account{accountId=%s, name='Adria'}", accountId);
        String result = account.toString();

        assertEquals(expectedResult, result);
    }

    @Test
    void testEqualsWithDifferentClass() {
        Object differentObject = new Object();
        Account account = Account.create(UUID.randomUUID(), "Adria");
        boolean equals = account.equals(differentObject);
        assertFalse(equals);
    }
}