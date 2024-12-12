/*
package be.howest.adria.shared;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.logging.Logger;

import static be.howest.adria.shared.TestConstants.*;

public class TestExampleRequests {
    private static final Logger LOGGER = Logger.getLogger(TestExampleRequests.class.getName());
    private static final HttpClient client = HttpClient.newHttpClient();

    public static HttpResponse<String> updateScheduleItemById(String adriaId, String scheduleId, String body){
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(String.format(API_URL_UPDATE_SCHEDULE_ITEM, adriaId, scheduleId)))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();
        return sendRequest(request);
    }

    public static HttpResponse<String> createScheduleItem(String adriaId, String body){
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(String.format(API_URL_CREATE_SCHEDULE_ITEM, adriaId)))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();
        return sendRequest(request);
    }


    public static HttpResponse<String> scheduleItemsByAccountId(String adriaId){
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(String.format(API_URL_SCHEDULE_ITEM_BY_ID, adriaId)))
                .GET()
                .build();
        return sendRequest(request);
    }

    private static HttpResponse<String> sendRequest(HttpRequest request) {
        try{
            LOGGER.info("Sending request: " + request.toString());
            return client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e){
            throw new RuntimeException("Failed to send request", e);
        }
    }


}

 */
