package be.howest.adria.application.pickupdrones;

import java.util.UUID;

public class GetAllAssignedToPickUpDronesInput {
    public final UUID accountId;

    public GetAllAssignedToPickUpDronesInput(UUID accountId) {
        this.accountId = accountId;
    }
}
