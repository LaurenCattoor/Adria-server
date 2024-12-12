package be.howest.adria.infrastructure.webapi.responsehandlers;

import be.howest.adria.domain.ScheduleItem;
import be.howest.adria.infrastructure.shared.utils.GsonConverter;
import be.howest.adria.infrastructure.webapi.shared.ApiResult;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;
import io.vertx.ext.web.RoutingContext;

import java.util.List;

public class ScheduleItemsByAccountIdResponseHandler implements ResponseHandler<List<ScheduleItem>> {
    private final RoutingContext ctx;

    public ScheduleItemsByAccountIdResponseHandler(RoutingContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void handle(List<ScheduleItem> response) {
        ApiResult.ok(ctx, GsonConverter.toJson(response));
    }
}
