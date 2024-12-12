package be.howest.adria.infrastructure.webapi.responsehandlers;

import be.howest.adria.application.pickupdrones.CreateScheduleItemOutput;
import be.howest.adria.application.pickupdrones.UpdateScheduleItemByIdOutput;
import be.howest.adria.infrastructure.shared.utils.GsonConverter;
import be.howest.adria.infrastructure.webapi.shared.ApiResult;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;
import io.vertx.ext.web.RoutingContext;

public class UpdateScheduleItemByIdResponseHandler implements ResponseHandler<UpdateScheduleItemByIdOutput> {
    private final RoutingContext ctx;

    public UpdateScheduleItemByIdResponseHandler(RoutingContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void handle(UpdateScheduleItemByIdOutput response) {
        ApiResult.ok(ctx, GsonConverter.toJson(response));
    }
}
