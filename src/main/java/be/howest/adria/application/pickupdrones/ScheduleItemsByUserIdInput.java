package be.howest.adria.application.pickupdrones;

import java.util.UUID;

public class ScheduleItemsByUserIdInput {
    public final UUID userId;

    public ScheduleItemsByUserIdInput(UUID userId) {
        this.userId = userId;
    }
}
