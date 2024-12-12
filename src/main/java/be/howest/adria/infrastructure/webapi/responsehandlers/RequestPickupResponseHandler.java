package be.howest.adria.infrastructure.webapi.responsehandlers;

import be.howest.adria.application.pickupdrones.RequestPickupOutput;
import be.howest.adria.infrastructure.shared.utils.GsonConverter;
import be.howest.adria.infrastructure.webapi.shared.ApiResult;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;
import io.vertx.ext.web.RoutingContext;

public class RequestPickupResponseHandler implements ResponseHandler<RequestPickupOutput> {
    private final RoutingContext ctx;

    public RequestPickupResponseHandler(RoutingContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void handle(RequestPickupOutput output) {
        ApiResult.ok(ctx, GsonConverter.toJson(output));
    }
}
