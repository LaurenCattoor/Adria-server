package be.howest.adria.application.pickupdrones;

import java.util.UUID;

public class GetPickupsByAccountIdInput {
    public final UUID accountId;

    public GetPickupsByAccountIdInput(UUID accountId) {
        this.accountId = accountId;
    }
}
