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

import static be.howest.adria.shared.TestConstants.*;

class UpdateScheduleItemByIdTest {
    @BeforeEach
    void setUp(){
        WebApiTestUtils.waitForServer(API_URL_HEALTH_CHECK);
    }

    @AfterEach
    void tearDown(){
        WebApiTestUtils.tearDownWebApi();
    }

    @Test
    @Disabled("Pipeline lacks push-notification credentials.")
    void updateScheduleItemById() {
        String scheduleItemBody = TestModels.createScheduleItemBody(ACCOUNT_ID);
        HttpResponse<String> createResponse = TestExampleRequests.createScheduleItem(ACCOUNT_ID, scheduleItemBody);
        WebApiTestUtils.assertCreated(createResponse);

        String updatedScheduleItemBody = TestModels.createUpdatedScheduleItemBody(ACCOUNT_ID);
        HttpResponse<String> updateResponse = TestExampleRequests.updateScheduleItemById(ACCOUNT_ID, SCHEDULE_ID, updatedScheduleItemBody);
        WebApiTestUtils.assertOk(updateResponse);
    }

    @Test
    @Disabled("Pipeline lacks push-notification credentials.")
    void updateScheduleItemByIdNoAccount() {
        String wrongId = UUID.randomUUID().toString();
        String scheduleItemBody = TestModels.createScheduleItemBody(wrongId);
        HttpResponse<String> createResponse = TestExampleRequests.createScheduleItem(wrongId, scheduleItemBody);
        WebApiTestUtils.assertNotFound(createResponse);

        String updatedScheduleItemBody = TestModels.createUpdatedScheduleItemBody(wrongId);
        HttpResponse<String> updateResponse = TestExampleRequests.updateScheduleItemById(wrongId, SCHEDULE_ID, updatedScheduleItemBody);
        WebApiTestUtils.assertNotFound(updateResponse);
    }
}
