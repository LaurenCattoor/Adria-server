package be.howest.adria.infrastructure.webapi.responsehandlers;

import be.howest.adria.application.pickupdrones.CreateScheduleItemOutput;
import be.howest.adria.infrastructure.shared.utils.GsonConverter;
import be.howest.adria.infrastructure.webapi.shared.ApiResult;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;
import io.vertx.ext.web.RoutingContext;

public class CreateScheduleItemResponseHandler implements ResponseHandler<CreateScheduleItemOutput> {
    private final RoutingContext ctx;

    public CreateScheduleItemResponseHandler(RoutingContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void handle(CreateScheduleItemOutput response) {
        ApiResult.created(ctx, GsonConverter.toJson(response));
    }
}
