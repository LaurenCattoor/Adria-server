package be.howest.adria.domain;

import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class SubscriptionTests {

    @Test
    void testCreateSubscription() {
        UUID subscriptionId = UUID.randomUUID();
        Date startDate = new Date();
        float price = 0;
        Date endDate = new Date();

        Subscription subscription = Subscription.create(subscriptionId, startDate, price, endDate);
        Subscription subscription2 = Subscription.create(startDate, price, endDate);

        assertNotNull(subscription);
        assertNotNull(subscription2);

    }

    @Test
    void testIsActive(){
        UUID subscriptionId = UUID.randomUUID();
        Date startDate = new Date();
        float price = 0;
        Date endDate = new Date();

        Subscription subscription = Subscription.create(subscriptionId, startDate, price, endDate);

        assertFalse(subscription.isActive());
    }

    @Test
    void testGetSubscriptionId(){
        UUID subscriptionId = UUID.randomUUID();
        Date startDate = new Date();
        float price = 0;
        Date endDate = new Date();

        Subscription subscription = Subscription.create(subscriptionId, startDate, price, endDate);

        assertNotNull(subscription.getSubscriptionId());
    }

    @Test
    void testGetStartDate(){
        UUID subscriptionId = UUID.randomUUID();
        Date startDate = new Date();
        float price = 0;
        Date endDate = new Date();

        Subscription subscription = Subscription.create(subscriptionId, startDate, price, endDate);

        assertEquals(startDate, subscription.getStartDate());
    }

    @Test
    void testGetPrice(){
        UUID subscriptionId = UUID.randomUUID();
        Date startDate = new Date();
        float price = 0;
        Date endDate = new Date();

        Subscription subscription = Subscription.create(subscriptionId, startDate, price, endDate);

        assertEquals(price, subscription.getPrice());
    }

    @Test
    void testGetEndDate(){
        UUID subscriptionId = UUID.randomUUID();
        Date startDate = new Date();
        float price = 0;
        Date endDate = new Date();

        Subscription subscription = Subscription.create(subscriptionId, startDate, price, endDate);

        assertEquals(endDate, subscription.getEndDate());
    }

    @Test
    void testSetEndDate(){
        UUID subscriptionId = UUID.randomUUID();
        Date startDate = new Date();
        float price = 0;
        Date endDate = new Date();

        Subscription subscription = Subscription.create(subscriptionId, startDate, price, endDate);

        Date newEndDate = new Date();
        subscription.setEndDate(newEndDate);

        assertEquals(newEndDate, subscription.getEndDate());
    }
}
