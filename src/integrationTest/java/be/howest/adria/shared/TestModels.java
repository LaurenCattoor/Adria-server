package be.howest.adria.shared;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;


public class TestModels {
    private static final ObjectMapper objectMapper = new ObjectMapper();

    private TestModels() {}

    public static String createScheduleItemBody(String accountId) {
        ObjectNode customJson = objectMapper.createObjectNode();
        customJson.put("adriaId", accountId);
        customJson.put("trashType", "HAZARDOUS");
        customJson.put("frequency", "WEEKLY");
        customJson.putObject("scheduleDate")
                .put("scheduleDay", "MONDAY")
                .put("scheduleTime", 3624528455000L);

        return customJson.toString();
    }

    public static String createUpdatedScheduleItemBody(String adriaId) {
        ObjectNode customJson = objectMapper.createObjectNode();
        customJson.put("adriaId", adriaId);
        customJson.put("disabled", true);
        return customJson.toString();
    }
}
