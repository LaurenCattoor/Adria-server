package be.howest.adria.infrastructure.webapi.responsehandlers;

import be.howest.adria.application.pickupdrones.GetPickupsByAccountIdOutput;
import be.howest.adria.infrastructure.shared.utils.GsonConverter;
import be.howest.adria.infrastructure.webapi.shared.ApiResult;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;
import io.vertx.ext.web.RoutingContext;

public class GetPickupsByAccountIdResponseHandler implements ResponseHandler<GetPickupsByAccountIdOutput> {
    private final RoutingContext ctx;

    public GetPickupsByAccountIdResponseHandler(RoutingContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void handle(GetPickupsByAccountIdOutput response) {
        ApiResult.ok(ctx, GsonConverter.toJson(response));
    }
}
