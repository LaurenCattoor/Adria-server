package be.howest.adria.main.factories;

import be.howest.adria.application.contracts.repositories.DroneRepository;
import be.howest.adria.application.pickupdrones.UpdateDroneLocation;
import be.howest.adria.infrastructure.persistence.repositories.SqliteDroneRepository;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.controllers.UpdateDroneLocationController;
import be.howest.adria.infrastructure.webapi.shared.Request;
import io.vertx.ext.web.RoutingContext;

public class WebApiControllerFactory {
    private static final WebApiControllerFactory instance = new WebApiControllerFactory();
    private final DroneRepository droneRepository = SqliteDroneRepository.instance();

    public static WebApiControllerFactory instance() {
        return instance;
    }

    private WebApiControllerFactory() {}

    // This sonar smell will go away when you implement multiple controllers.
    public Controller<Request> createController(String operationId, RoutingContext ctx) {
        // This sonar smell will go away when you implement multiple controllers.
        switch (operationId) {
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
}
