package be.howest.adria.application.pickupdrones;

import java.util.UUID;

public class CancelPickupInput {
    public final UUID adriaId;

    public CancelPickupInput(UUID adriaId) {
        this.adriaId = adriaId;
    }
}
