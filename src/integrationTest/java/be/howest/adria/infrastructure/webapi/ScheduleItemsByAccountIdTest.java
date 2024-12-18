package be.howest.adria.infrastructure.webapi;

import be.howest.adria.shared.TestExampleRequests;
import be.howest.adria.shared.WebApiTestUtils;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.net.http.HttpResponse;

import static be.howest.adria.shared.TestConstants.ACCOUNT_ID;
import static be.howest.adria.shared.TestConstants.API_URL_HEALTH_CHECK;

class ScheduleItemsByAccountIdTest {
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
    void scheduleItemsByAccountIdTest() {
        HttpResponse<String> response = TestExampleRequests.scheduleItemsByAccountId(ACCOUNT_ID);
        WebApiTestUtils.assertOk(response);
    }
}
