package be.howest.adria.infrastructure.webapi.responsehandlers;

import be.howest.adria.application.pickupdrones.CreatePickupPointOutput;
import be.howest.adria.infrastructure.shared.utils.GsonConverter;
import be.howest.adria.infrastructure.webapi.shared.ApiResult;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;
import io.vertx.ext.web.RoutingContext;

public class CreatePickupPointResponseHandler implements ResponseHandler<CreatePickupPointOutput> {
    private final RoutingContext ctx;

    public CreatePickupPointResponseHandler(RoutingContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void handle(CreatePickupPointOutput response) {
        ApiResult.created(ctx, GsonConverter.toJson(response));
    }
}
