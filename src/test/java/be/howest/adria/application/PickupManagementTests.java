package be.howest.adria.application;

import be.howest.adria.application.contracts.EventNotifier;
import be.howest.adria.application.pickupdrones.*;
import be.howest.adria.domain.*;
import be.howest.adria.domain.enums.DroneStatus;
import be.howest.adria.domain.enums.PickupStatus;
import be.howest.adria.domain.enums.TrashType;
import be.howest.adria.shared.MockAccountRepository;
import be.howest.adria.shared.MockDroneRepository;
import be.howest.adria.shared.MockPickupRepository;
import be.howest.adria.shared.MockPushServer;
import be.howest.adria.shared.outputs.MockCancelPickupOutputPort;
import be.howest.adria.shared.outputs.MockGetAllAssignedToPickUpDronesOutputPort;
import be.howest.adria.shared.outputs.MockGetPickupsByAccountIdOutputPort;
import be.howest.adria.shared.outputs.MockRequestPickupOutputPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PickupManagementTests {
    private MockAccountRepository mockAccountRepository;
    private MockPickupRepository mockPickupRepository;
    private MockDroneRepository mockDroneRepository;

    private RequestPickup requestPickupUseCase;
    private CancelPickup cancelPickupUseCase;
    private EventNotifier mockEventNotifier;
    private GetPickupsByAccountId getPickupsByAccountIdUseCase;
    private GetAllAssignedToPickUpDrones getAllAssignedToPickUpDronesUseCase;

    private MockGetAllAssignedToPickUpDronesOutputPort getAllAssignedToPickUpDronesOutputPort = new MockGetAllAssignedToPickUpDronesOutputPort();

    @BeforeEach
    void setUp() {
        mockAccountRepository = new MockAccountRepository();
        mockPickupRepository = new MockPickupRepository();
        mockEventNotifier = new MockPushServer();
        mockDroneRepository = new MockDroneRepository();

        requestPickupUseCase = new RequestPickup(
                mockAccountRepository,
                mockPickupRepository,
                mockDroneRepository,
                new MockRequestPickupOutputPort(),
                mockEventNotifier
        );
        cancelPickupUseCase = new CancelPickup(
                mockAccountRepository,
                mockPickupRepository,
                new MockCancelPickupOutputPort()
        );
        getPickupsByAccountIdUseCase = new GetPickupsByAccountId(
                mockAccountRepository,
                mockPickupRepository,
                new MockGetPickupsByAccountIdOutputPort()
        );
        getAllAssignedToPickUpDronesUseCase = new GetAllAssignedToPickUpDrones(
                mockPickupRepository,
                mockDroneRepository,
                getAllAssignedToPickUpDronesOutputPort
        );
    }

    @Test
    void testRequestPickup_success() {
        // Arrange
        UUID accountId1 = UUID.randomUUID();
        UUID accountId2 = UUID.randomUUID();
        Account account1 = Account.create(accountId1, "Jurre");
        Account account2 = Account.create(accountId2, "Niels");
        mockAccountRepository.save(account1);
        mockAccountRepository.save(account2);

        Drone drone1 = Drone.create(75, DroneStatus.AVAILABLE);
        Drone drone2 = Drone.create(100, DroneStatus.AVAILABLE);
        mockDroneRepository.save(drone1);
        mockDroneRepository.save(drone2);

        // Act
        requestPickupUseCase.execute(
                new RequestPickupInput(
                        accountId1,
                        new Location(15, 12, 51),
                        TrashType.BULK
                )
        );

        requestPickupUseCase.execute(
                new RequestPickupInput(
                        accountId2,
                        new Location(15, 12, 51),
                        TrashType.BULK
                )
        );

        // Assert
        assertEquals(1, mockPickupRepository.byAccountId(accountId1).size());
        assertEquals(2, mockPickupRepository.findAll().size());
    }

    @Test
    void testRequestPickup_incorrectAccountId() {
        // Arrange
        Account account = Account.create("Jurre");
        mockAccountRepository.save(account);

        // Act
        UUID randomAccountId = UUID.randomUUID();
        RequestPickupInput input = new RequestPickupInput(
                randomAccountId,
                new Location(15, 12, 51),
                TrashType.BULK
        );

        // Assert
        assertThrows(NoSuchElementException.class, () -> requestPickupUseCase.execute(input));
    }

    @Test
    void testRequestPickup_noAvailableDrones() {
        // Arrange
        Account account = Account.create("Jurre");
        mockAccountRepository.save(account);

        Drone drone1 = Drone.create(75, DroneStatus.BUSY);
        Drone drone2 = Drone.create(50, DroneStatus.MAINTENANCE);
        Drone drone3 = Drone.create(100, DroneStatus.DISABLED);
        Drone drone4 = Drone.create(75, DroneStatus.BUSY);
        mockDroneRepository.save(drone1);
        mockDroneRepository.save(drone2);
        mockDroneRepository.save(drone3);
        mockDroneRepository.save(drone4);

        // Act
        RequestPickupInput input = new RequestPickupInput(
                account.getAccountId(),
                new Location(15, 12, 51),
                TrashType.BULK
        );

        // Assert
        assertThrows(IllegalStateException.class, () -> requestPickupUseCase.execute(input));
    }


    @Test
    void testGetPickupsByAccountId_success() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        Account account = Account.create(accountId, "Jurre");
        mockAccountRepository.save(account);

        Drone drone1 = Drone.create(75, DroneStatus.AVAILABLE);
        Drone drone2 = Drone.create(100, DroneStatus.BUSY);
        mockDroneRepository.save(drone1);
        mockDroneRepository.save(drone2);

        requestPickupUseCase.execute(
                new RequestPickupInput(
                        accountId,
                        new Location(15, 12, 51),
                        TrashType.BULK
                )
        );

        // Act
        getPickupsByAccountIdUseCase.execute(
                new GetPickupsByAccountIdInput(accountId)
        );

        // Assert
        assertEquals(1, mockPickupRepository.byAccountId(accountId).size());
    }

    @Test
    void testGetPickupsByAccountId_incorrectAccountId() {
        // Arrange
        Account account = Account.create("Jurre");
        mockAccountRepository.save(account);

        // Act
        UUID randomAccountId = UUID.randomUUID();
        GetPickupsByAccountIdInput input = new GetPickupsByAccountIdInput(randomAccountId);

        // Assert
        assertThrows(NoSuchElementException.class, () -> getPickupsByAccountIdUseCase.execute(input));
    }

    @Test
    void testGetPickupsByAccountId_noPickups() {
        // Arrange
        Account account = Account.create("Jurre");
        mockAccountRepository.save(account);

        // Act
        getPickupsByAccountIdUseCase.execute(
                new GetPickupsByAccountIdInput(account.getAccountId())
        );

        // Assert
        assertEquals(0, mockPickupRepository.byAccountId(account.getAccountId()).size());
    }

    @Test
    void testCancelPickup_success() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        Account account = Account.create(accountId, "Jurre");
        mockAccountRepository.save(account);

        Drone drone = Drone.create(75, DroneStatus.AVAILABLE);
        mockDroneRepository.save(drone);

        requestPickupUseCase.execute(
                new RequestPickupInput(
                        accountId,
                        new Location(15, 12, 51),
                        TrashType.BULK
                )
        );

        Pickup pickup = mockPickupRepository.byAccountId(accountId).get(0);

        // Act
        cancelPickupUseCase.execute(
                new CancelPickupInput(accountId)
        );

        // Assert
        assertEquals(PickupStatus.CANCELED, pickup.getStatus());
    }

    @Test
    void testCancelPickup_incorrectAccountId() {
        // Arrange
        Account account = Account.create("Jurre");
        mockAccountRepository.save(account);

        // Act
        UUID randomAccountId = UUID.randomUUID();
        CancelPickupInput input = new CancelPickupInput(randomAccountId);

        // Assert
        assertThrows(NoSuchElementException.class, () -> cancelPickupUseCase.execute(input));
    }

    @Test
    void testCancelPickup_noPickups() {
        // Arrange
        Account account = Account.create("Jurre");
        mockAccountRepository.save(account);

        // Act
        CancelPickupInput input = new CancelPickupInput(account.getAccountId());

        // Assert
        assertThrows(NoSuchElementException.class, () -> cancelPickupUseCase.execute(input));
    }

    @Test
    void testCancelPickup_noScheduledOrBusyPickups() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        Account account = Account.create(accountId, "Jurre");
        mockAccountRepository.save(account);

        Drone drone = Drone.create(75, DroneStatus.AVAILABLE);
        mockDroneRepository.save(drone);

        requestPickupUseCase.execute(
                new RequestPickupInput(
                        accountId,
                        new Location(15, 12, 51),
                        TrashType.BULK
                )
        );

        Pickup pickup = mockPickupRepository.byAccountId(accountId).get(0);
        pickup.setPickupStatus(PickupStatus.COMPLETED);

        // Act
        CancelPickupInput input = new CancelPickupInput(accountId);

        // Assert
        assertThrows(NoSuchElementException.class, () -> cancelPickupUseCase.execute(input));
    }

    @Test
    void testGetAllAssignedToPickUpDrones_success() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        Account account = Account.create(accountId, "Jurre");
        mockAccountRepository.save(account);

        Drone drone1 = Drone.create(75, DroneStatus.AVAILABLE);
        Drone drone2 = Drone.create(100, DroneStatus.BUSY);
        mockDroneRepository.save(drone1);
        mockDroneRepository.save(drone2);

        requestPickupUseCase.execute(
                new RequestPickupInput(
                        accountId,
                        new Location(15, 12, 51),
                        TrashType.BULK
                )
        );

        // Act
        getAllAssignedToPickUpDronesUseCase.execute(
                new GetAllAssignedToPickUpDronesInput(accountId)
        );

        // Assert
        assertEquals(1, mockPickupRepository.byAccountId(accountId).size());
    }

    @Test
    void testGetAllAssignedToPickUpDrones_incorrectAccountId() {
        // Arrange
        Account account = Account.create("Jurre");
        mockAccountRepository.save(account);

        // Act
        UUID randomAccountId = UUID.randomUUID();
        GetAllAssignedToPickUpDronesInput input = new GetAllAssignedToPickUpDronesInput(randomAccountId);
        getAllAssignedToPickUpDronesUseCase.execute(input);
        // Assert
        assertEquals(0, getAllAssignedToPickUpDronesOutputPort.output.drones.size());
    }

    @Test
    void testGetAllAssignedToPickUpDrones_noPickups() {
        // Arrange
        Account account = Account.create("Jurre");
        mockAccountRepository.save(account);

        // Act
        getAllAssignedToPickUpDronesUseCase.execute(
                new GetAllAssignedToPickUpDronesInput(account.getAccountId())
        );

        // Assert
        assertEquals(0, mockPickupRepository.byAccountId(account.getAccountId()).size());
    }
}
