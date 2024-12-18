package be.howest.adria.infrastructure.webapi;

import be.howest.adria.shared.TestExampleRequests;
import be.howest.adria.shared.TestModels;
import be.howest.adria.shared.WebApiTestUtils;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.net.http.HttpResponse;
import java.util.UUID;

import static be.howest.adria.shared.TestConstants.ACCOUNT_ID;
import static be.howest.adria.shared.TestConstants.API_URL_HEALTH_CHECK;

class CreateScheduleItemTest {
    @BeforeEach
    void setUp() {
        WebApiTestUtils.waitForServer(API_URL_HEALTH_CHECK);
    }

    @AfterEach
    void tearDown() {
        WebApiTestUtils.tearDownWebApi();
    }

    @Test
    @Disabled("Pipeline lacks push-notification credentials.")
    void createScheduleItem() {
        String scheduleItemBody = TestModels.createScheduleItemBody(ACCOUNT_ID);
        HttpResponse<String> response = TestExampleRequests.createScheduleItem(ACCOUNT_ID, scheduleItemBody);
        WebApiTestUtils.assertCreated(response);
    }

    @Test
    @Disabled("Pipeline lacks push-notification credentials.")
    void createScheduleItemNoAccount() {
        String wrongId = UUID.randomUUID().toString();
        String scheduleItemBody = TestModels.createScheduleItemBody(wrongId);
        HttpResponse<String> response = TestExampleRequests.createScheduleItem(wrongId, scheduleItemBody);
        WebApiTestUtils.assertNotFound(response);
    }
}
