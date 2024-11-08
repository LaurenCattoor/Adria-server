package be.howest.adria.application.pickupdrones;

import java.util.UUID;

public class ScheduleItemsByAccountIdInput {
    public final UUID accountId;

    public ScheduleItemsByAccountIdInput(UUID accountId) {
        this.accountId = accountId;
    }
}
