package be.howest.adria.main.factories;

import be.howest.adria.application.contracts.repositories.DroneRepository;
import be.howest.adria.application.contracts.repositories.DroneRepository;
import be.howest.adria.application.contracts.repositories.PickupRepository;
import be.howest.adria.application.contracts.repositories.ScheduleItemRepository;
import be.howest.adria.application.pickupdrones.CreateScheduleItem;
import be.howest.adria.application.pickupdrones.RequestPickup;
import be.howest.adria.application.pickupdrones.ScheduleItemsByAccountId;
import be.howest.adria.infrastructure.persistence.repositories.SqliteDroneRepository;
import be.howest.adria.infrastructure.persistence.repositories.SqlitePickupRepository;
import be.howest.adria.application.pickupdrones.UpdateDroneLocation;
import be.howest.adria.infrastructure.persistence.repositories.SqliteDroneRepository;
import be.howest.adria.infrastructure.persistence.repositories.SqliteScheduleItemRepository;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.controllers.CreateScheduleItemController;
import be.howest.adria.infrastructure.webapi.controllers.RequestPickupController;
import be.howest.adria.infrastructure.webapi.controllers.ScheduleItemsByAccountIdController;
import be.howest.adria.infrastructure.webapi.presenters.RequestPickupPresenter;
import be.howest.adria.infrastructure.webapi.controllers.UpdateDroneLocationController;
import be.howest.adria.infrastructure.webapi.presenters.ScheduleItemsByAccountIdPresenter;
import be.howest.adria.infrastructure.webapi.responsehandlers.RequestPickupResponseHandler;
import be.howest.adria.infrastructure.webapi.responsehandlers.ScheduleItemsByAccountIdResponseHandler;
import be.howest.adria.infrastructure.webapi.shared.Request;
import io.vertx.ext.web.RoutingContext;

public class WebApiControllerFactory {
    private static final WebApiControllerFactory instance = new WebApiControllerFactory();
    private final ScheduleItemRepository scheduleItemRepository = SqliteScheduleItemRepository.instance();
    private final DroneRepository droneRepository = SqliteDroneRepository.instance();
    private final PickupRepository pickupRepository = SqlitePickupRepository.instance();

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
            case "requestPickup":
                return createRequestPickupController(ctx);
            case "sendState":
                return createUpdateDroneLocationController();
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

    private Controller<Request> createRequestPickupController(RoutingContext ctx) {
        RequestPickupResponseHandler responseHandler = new RequestPickupResponseHandler(ctx);
        RequestPickupPresenter presenter = new RequestPickupPresenter(responseHandler);
        RequestPickup useCase = new RequestPickup(droneRepository, pickupRepository, presenter);

        return new RequestPickupController(useCase); }
}
