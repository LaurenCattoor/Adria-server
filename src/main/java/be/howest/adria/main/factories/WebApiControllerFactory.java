package be.howest.adria.main.factories;

import be.howest.adria.application.contracts.EventNotifier;
import be.howest.adria.application.contracts.repositories.*;
import be.howest.adria.application.pickupdrones.*;
import be.howest.adria.infrastructure.persistence.repositories.*;
import be.howest.adria.infrastructure.pushnotifications.server.PushServer;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.controllers.*;
import be.howest.adria.infrastructure.webapi.presenters.*;
import be.howest.adria.infrastructure.webapi.responsehandlers.*;
import be.howest.adria.infrastructure.webapi.shared.Request;
import io.vertx.ext.web.RoutingContext;

public class WebApiControllerFactory {
    private static final WebApiControllerFactory instance = new WebApiControllerFactory();
    private final ScheduleItemRepository scheduleItemRepository = SqliteScheduleItemRepository.instance();
    private final DroneRepository droneRepository = SqliteDroneRepository.instance();
    private final PickupRepository pickupRepository = SqlitePickupRepository.instance();
    private final AccountRepository accountRepository = SqliteAccountRepository.instance();
    private final PickupPointRepository pickupPointRepository = SqlitePickupPointRepository.instance();
    private final EventNotifier eventNotifier = PushServer.instance();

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
                return createCreateScheduleItemController(ctx);
            case "updateSchedule":
                return createUpdateScheduleItemByIdInputController(ctx);
            case "requestPickup":
                return createRequestPickupController(ctx);
            case "sendState":
                return createUpdateDroneLocationController();
            case "getAssignedDrones":
                return createGetAllAssignedToPickUpDronesController(ctx);
            case "getDroneLocation":
                return createGetDroneLocationController(ctx);
            case "createPickupPoint":
                return createCreatePickupPointController(ctx);
            case "getPickups":
                return createGetPickupsByAccountIdController(ctx);
            case "cancelPickup":
                return createCancelPickupController(ctx);
            case "sendPickupData":
                return createSendCollectedPickupDataController();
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
        ScheduleItemsByAccountId useCase = new ScheduleItemsByAccountId(scheduleItemRepository, accountRepository, outPort);

        return new ScheduleItemsByAccountIdController(useCase);
    }

    private CreateScheduleItemController createCreateScheduleItemController(RoutingContext ctx) {
        CreateScheduleItemResponseHandler responseHandler = new CreateScheduleItemResponseHandler(ctx);
        CreateScheduleItemPresenter outPort = new CreateScheduleItemPresenter(responseHandler);
        CreateScheduleItem useCase = new CreateScheduleItem(scheduleItemRepository, accountRepository, outPort);

        return new CreateScheduleItemController(useCase);
    }

    private GetAllAssignedToPickUpDronesController createGetAllAssignedToPickUpDronesController(RoutingContext ctx) {
        GetAllAssignedToPickUpDronesResponseHandler responseHandler = new GetAllAssignedToPickUpDronesResponseHandler(ctx);
        GetAllAssignedToPickUpDronesPresenter outPort = new GetAllAssignedToPickUpDronesPresenter(responseHandler);
        GetAllAssignedToPickUpDrones useCase = new GetAllAssignedToPickUpDrones(pickupRepository, droneRepository, outPort);

        return new GetAllAssignedToPickUpDronesController(useCase);
    }

    private UpdateScheduleItemByIdController createUpdateScheduleItemByIdInputController(RoutingContext ctx) {
        UpdateScheduleItemByIdResponseHandler responseHandler = new UpdateScheduleItemByIdResponseHandler(ctx);
        UpdateScheduleItemByIdPresenter outPort = new UpdateScheduleItemByIdPresenter(responseHandler);
        UpdateScheduleItemById useCase = new UpdateScheduleItemById(scheduleItemRepository, accountRepository, outPort);

        return new UpdateScheduleItemByIdController(useCase);
    }

    private GetDroneLocationController createGetDroneLocationController(RoutingContext ctx) {
        GetDroneLocationResponseHandler responseHandler = new GetDroneLocationResponseHandler(ctx);
        GetDroneLocationPresenter outPort = new GetDroneLocationPresenter(responseHandler);
        GetDroneLocation useCase = new GetDroneLocation(droneRepository, outPort);

        return new GetDroneLocationController(useCase);
    }

    private RequestPickupController createRequestPickupController(RoutingContext ctx) {
        RequestPickupResponseHandler responseHandler = new RequestPickupResponseHandler(ctx);
        RequestPickupPresenter presenter = new RequestPickupPresenter(responseHandler);
        RequestPickup useCase = new RequestPickup(accountRepository, pickupRepository, droneRepository, presenter, eventNotifier);

        return new RequestPickupController(useCase);
    }

    private CreatePickupPointController createCreatePickupPointController(RoutingContext ctx) {
        CreatePickupPointResponseHandler responseHandler = new CreatePickupPointResponseHandler(ctx);
        CreatePickupPointPresenter presenter = new CreatePickupPointPresenter(responseHandler);
        CreatePickupPoint useCase = new CreatePickupPoint(pickupPointRepository, presenter);

        return new CreatePickupPointController(useCase);
    }

    private GetPickupsByAccountIdController createGetPickupsByAccountIdController(RoutingContext ctx) {
        GetPickupsByAccountIdResponseHandler responseHandler = new GetPickupsByAccountIdResponseHandler(ctx);
        GetPickupsByAccountIdPresenter presenter = new GetPickupsByAccountIdPresenter(responseHandler);
        GetPickupsByAccountId useCase = new GetPickupsByAccountId(accountRepository, pickupRepository, presenter);

        return new GetPickupsByAccountIdController(useCase);
    }

    private SendCollectedPickupDataController createSendCollectedPickupDataController() {
        SendCollectedPickupData useCase = new SendCollectedPickupData(droneRepository);
        return new SendCollectedPickupDataController(useCase);
    }

    private CancelPickupController createCancelPickupController(RoutingContext ctx) {
        CancelPickupResponseHandler responseHandler = new CancelPickupResponseHandler(ctx);
        CancelPickupPresenter presenter = new CancelPickupPresenter(responseHandler);
        CancelPickup useCase = new CancelPickup(accountRepository, pickupRepository, presenter);

        return new CancelPickupController(useCase);
    }
}
