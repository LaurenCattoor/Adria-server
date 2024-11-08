package be.howest.adria.main.factories;

import be.howest.adria.application.contracts.repositories.DroneRepository;
import be.howest.adria.application.contracts.repositories.ScheduleItemRepository;
import be.howest.adria.application.pickupdrones.CreateScheduleItem;
import be.howest.adria.application.pickupdrones.GetDroneLocation;
import be.howest.adria.application.pickupdrones.ScheduleItemsByAccountId;
import be.howest.adria.application.pickupdrones.UpdateDroneLocation;
import be.howest.adria.infrastructure.persistence.repositories.SqliteDroneRepository;
import be.howest.adria.infrastructure.persistence.repositories.SqliteScheduleItemRepository;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.controllers.CreateScheduleItemController;
import be.howest.adria.infrastructure.webapi.controllers.GetDroneLocationController;
import be.howest.adria.infrastructure.webapi.controllers.ScheduleItemsByAccountIdController;
import be.howest.adria.infrastructure.webapi.controllers.UpdateDroneLocationController;
import be.howest.adria.infrastructure.webapi.presenters.GetDroneLocationPresenter;
import be.howest.adria.infrastructure.webapi.presenters.ScheduleItemsByAccountIdPresenter;
import be.howest.adria.infrastructure.webapi.responsehandlers.GetDroneLocationResponseHandler;
import be.howest.adria.infrastructure.webapi.responsehandlers.ScheduleItemsByAccountIdResponseHandler;
import be.howest.adria.infrastructure.webapi.shared.Request;
import io.vertx.ext.web.RoutingContext;

public class WebApiControllerFactory {
    private static final WebApiControllerFactory instance = new WebApiControllerFactory();
    private final DroneRepository droneRepository = SqliteDroneRepository.instance();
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
            case "sendState":
                return createUpdateDroneLocationController();
            case "getDroneLocation":
                return createGetDroneLocationController(ctx);
            default:
                throw new IllegalArgumentException("Unknown operationId: " + operationId);
        }
    }

    private UpdateDroneLocationController createUpdateDroneLocationController() {
        UpdateDroneLocation useCase = new UpdateDroneLocation(droneRepository);
        return new UpdateDroneLocationController(useCase);
    }

    private ScheduleItemsByAccountIdController createScheduleItemsByUserIdController(RoutingContext ctx) {
        ScheduleItemsByAccountIdResponseHandler responseHandler = new ScheduleItemsByAccountIdResponseHandler(ctx);
        ScheduleItemsByAccountIdPresenter outPort = new ScheduleItemsByAccountIdPresenter(responseHandler);
        ScheduleItemsByAccountId useCase = new ScheduleItemsByAccountId(scheduleItemRepository, outPort);

        return new ScheduleItemsByAccountIdController(useCase);
    }

    private CreateScheduleItemController createCreateScheduleItemController() {
        CreateScheduleItem useCase = new CreateScheduleItem(scheduleItemRepository);
        return new CreateScheduleItemController(useCase);
    }

    private GetDroneLocationController createGetDroneLocationController(RoutingContext ctx) {
        GetDroneLocationResponseHandler responseHandler = new GetDroneLocationResponseHandler(ctx);
        GetDroneLocationPresenter outPort = new GetDroneLocationPresenter(responseHandler);
        GetDroneLocation useCase = new GetDroneLocation(droneRepository, outPort);

        return new GetDroneLocationController(useCase);
    }
}
