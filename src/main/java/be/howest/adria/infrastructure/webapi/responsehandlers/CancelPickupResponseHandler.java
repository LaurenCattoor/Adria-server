package be.howest.adria.infrastructure.webapi.responsehandlers;

import be.howest.adria.application.pickupdrones.CancelPickupOutput;
import be.howest.adria.infrastructure.shared.utils.GsonConverter;
import be.howest.adria.infrastructure.webapi.shared.ApiResult;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;
import io.vertx.ext.web.RoutingContext;

public class CancelPickupResponseHandler implements ResponseHandler<CancelPickupOutput> {
    private final RoutingContext ctx;

    public CancelPickupResponseHandler(RoutingContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void handle(CancelPickupOutput response) {
        ApiResult.ok(ctx, GsonConverter.toJson(response));
    }
}
