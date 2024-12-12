package be.howest.adria.infrastructure.webapi.responsehandlers;

import be.howest.adria.application.pickupdrones.GetDroneLocationOutput;
import be.howest.adria.infrastructure.shared.utils.GsonConverter;
import be.howest.adria.infrastructure.webapi.shared.ApiResult;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;
import io.vertx.ext.web.RoutingContext;

public class GetDroneLocationResponseHandler implements ResponseHandler<GetDroneLocationOutput> {
    private final RoutingContext ctx;

    public GetDroneLocationResponseHandler(RoutingContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void handle(GetDroneLocationOutput response) {
        ApiResult.ok(ctx, GsonConverter.toJson(response));
    }
}
