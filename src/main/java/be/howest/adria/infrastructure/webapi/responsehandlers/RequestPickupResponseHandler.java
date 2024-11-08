package be.howest.adria.infrastructure.webapi.responsehandlers;

import be.howest.adria.application.pickupdrones.RequestPickupOutput;
import be.howest.adria.infrastructure.webapi.shared.ApiResult;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;

public class RequestPickupResponseHandler implements ResponseHandler<RequestPickupOutput> {
    private final RoutingContext ctx;

    public RequestPickupResponseHandler(RoutingContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void handle(RequestPickupOutput output) {
//        JsonObject response = new JsonObject() // TODO: Pass RequestPickupOutput to ApiResult.ok instead of manual JSON (map) creation.
//                .put("pickupId", output.getPickup().getPickupId().toString())
//                .put("droneId", output.getDrone().getDroneId().toString())
//                .put("estimatedArrivalTime", output.getEstimatedArrivalTime());

        ApiResult.ok(ctx, output);
    }
}
