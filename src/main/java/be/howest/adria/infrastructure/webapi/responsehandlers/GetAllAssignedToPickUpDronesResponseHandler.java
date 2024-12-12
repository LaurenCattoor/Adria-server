package be.howest.adria.infrastructure.webapi.responsehandlers;

import be.howest.adria.domain.Drone;
import be.howest.adria.infrastructure.shared.utils.GsonConverter;
import be.howest.adria.infrastructure.webapi.shared.ApiResult;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;
import io.vertx.ext.web.RoutingContext;

import java.util.List;

public class GetAllAssignedToPickUpDronesResponseHandler implements ResponseHandler<List<Drone>> {
    private final RoutingContext ctx;

    public GetAllAssignedToPickUpDronesResponseHandler(RoutingContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void handle(List<Drone> response) {
        ApiResult.ok(ctx, GsonConverter.toJson(response));
    }
}
