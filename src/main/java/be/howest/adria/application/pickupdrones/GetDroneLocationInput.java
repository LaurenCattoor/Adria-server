package be.howest.adria.application.pickupdrones;

import java.util.UUID;

public class GetDroneLocationInput {
    public final UUID droneId;
    public final UUID accountId;

    public GetDroneLocationInput(UUID droneId, UUID accountId) {
        this.droneId = droneId;
        this.accountId = accountId;
    }
}
