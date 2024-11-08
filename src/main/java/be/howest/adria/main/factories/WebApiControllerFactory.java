package be.howest.adria.main.factories;

import be.howest.adria.application.contracts.repositories.ScheduleItemRepository;
import be.howest.adria.application.pickupdrones.CreateScheduleItem;
import be.howest.adria.application.pickupdrones.ScheduleItemsByAccountId;
import be.howest.adria.application.pickupdrones.UpdateScheduleItemById;
import be.howest.adria.infrastructure.persistence.repositories.SqliteScheduleItemRepository;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.controllers.CreateScheduleItemController;
import be.howest.adria.infrastructure.webapi.controllers.ScheduleItemsByAccountIdController;
import be.howest.adria.infrastructure.webapi.controllers.UpdateScheduleItemByIdController;
import be.howest.adria.infrastructure.webapi.presenters.ScheduleItemsByAccountIdPresenter;
import be.howest.adria.infrastructure.webapi.responsehandlers.ScheduleItemsByAccountIdResponseHandler;
import be.howest.adria.infrastructure.webapi.shared.Request;
import io.vertx.ext.web.RoutingContext;

public class WebApiControllerFactory {
    private static final WebApiControllerFactory instance = new WebApiControllerFactory();
    private final ScheduleItemRepository scheduleItemRepository = SqliteScheduleItemRepository.instance();

    public static WebApiControllerFactory instance() {
        return instance;
    }

    private WebApiControllerFactory() {
    }

    // This sonar smell will go away when you implement multiple controllers.
    public Controller<Request> createController(String operationId, RoutingContext ctx) {
        // This sonar smell will go away when you implement multiple controllers.
        switch (operationId) {
            case "scheduleItemsByUserId":
                return createScheduleItemsByUserIdController(ctx);
            case "createSchedule":
                return createCreateScheduleItemController();
            case "updateSchedule":
                return createUpdateScheduleItemByIdInputController();
            default:
                throw new IllegalArgumentException("Unknown operationId: " + operationId);
        }
    }

    private Controller<Request> createScheduleItemsByUserIdController(RoutingContext ctx) {
        ScheduleItemsByAccountIdResponseHandler responseHandler = new ScheduleItemsByAccountIdResponseHandler(ctx);
        ScheduleItemsByAccountIdPresenter outPort = new ScheduleItemsByAccountIdPresenter(responseHandler);
        ScheduleItemsByAccountId useCase = new ScheduleItemsByAccountId(scheduleItemRepository, outPort);

        return new ScheduleItemsByAccountIdController(useCase);
    }

    private Controller<Request> createCreateScheduleItemController() {
        CreateScheduleItem useCase = new CreateScheduleItem(scheduleItemRepository);
        return new CreateScheduleItemController(useCase);
    }

    private Controller<Request> createUpdateScheduleItemByIdInputController() {
        UpdateScheduleItemById useCase = new UpdateScheduleItemById(scheduleItemRepository);
        return new UpdateScheduleItemByIdController(useCase);
    }
}
