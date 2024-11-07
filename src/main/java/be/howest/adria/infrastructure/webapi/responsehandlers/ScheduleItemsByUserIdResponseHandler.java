package be.howest.adria.infrastructure.webapi.responsehandlers;

import be.howest.adria.domain.ScheduleItem;
import be.howest.adria.infrastructure.webapi.shared.ApiResult;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;
import io.vertx.ext.web.RoutingContext;

import java.util.List;

public class ScheduleItemsByUserIdResponseHandler implements ResponseHandler<List<ScheduleItem>> {
    private final RoutingContext ctx;

    public ScheduleItemsByUserIdResponseHandler(RoutingContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void handle(List<ScheduleItem> response) {
        ApiResult.ok(ctx, response);
    }
}
