package be.howest.adria.application;

import be.howest.adria.application.pickupdrones.*;
import be.howest.adria.domain.Account;
import be.howest.adria.domain.Location;
import be.howest.adria.domain.ScheduleDate;
import be.howest.adria.domain.ScheduleItem;
import be.howest.adria.domain.enums.DayOfTheWeek;
import be.howest.adria.domain.enums.ScheduleFrequency;
import be.howest.adria.domain.enums.TrashType;
import be.howest.adria.shared.MockAccountRepository;
import be.howest.adria.shared.MockPickupPointRepository;
import be.howest.adria.shared.MockScheduleItemRepository;
import be.howest.adria.shared.outputs.MockCreatePickupPointOutputPort;
import be.howest.adria.shared.outputs.MockCreateScheduleItemOutputPort;
import be.howest.adria.shared.outputs.MockScheduleItemsByAccountIdOutputPort;
import be.howest.adria.shared.outputs.MockUpdateScheduleItemByIdOutputPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.NoSuchElementException;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class PickupPointAndScheduleManagementTests {
    private MockAccountRepository mockAccountRepository;
    private MockPickupPointRepository mockPickupPointRepository;
    private MockScheduleItemRepository mockScheduleItemRepository;

    private CreatePickupPoint createPickupPointUseCase;
    private CreateScheduleItem createScheduleItemUseCase;
    private UpdateScheduleItemById updateScheduleItemByIdUseCase;
    private ScheduleItemsByAccountId scheduleItemsByAccountIdUseCase;

    private final MockScheduleItemsByAccountIdOutputPort scheduleItemsByAccountIdOutputPort = new MockScheduleItemsByAccountIdOutputPort();
    private final MockCreatePickupPointOutputPort createPickupPointOutputPort = new MockCreatePickupPointOutputPort();
    private final MockCreateScheduleItemOutputPort createScheduleItemOutputPort = new MockCreateScheduleItemOutputPort();
    private final MockUpdateScheduleItemByIdOutputPort updateScheduleItemByIdOutputPort = new MockUpdateScheduleItemByIdOutputPort();

    @BeforeEach
    void setUp() {
        mockAccountRepository = new MockAccountRepository();
        mockPickupPointRepository = new MockPickupPointRepository();
        mockScheduleItemRepository = new MockScheduleItemRepository();

        createPickupPointUseCase = new CreatePickupPoint(mockPickupPointRepository, createPickupPointOutputPort);
        createScheduleItemUseCase = new CreateScheduleItem(
                mockScheduleItemRepository,
                mockAccountRepository,
                createScheduleItemOutputPort
        );
        updateScheduleItemByIdUseCase = new UpdateScheduleItemById(
                mockScheduleItemRepository,
                mockAccountRepository,
                updateScheduleItemByIdOutputPort
        );
        scheduleItemsByAccountIdUseCase = new ScheduleItemsByAccountId(
                mockScheduleItemRepository,
                mockAccountRepository,
                scheduleItemsByAccountIdOutputPort
        );
    }

    @Test
    void testCreatePickupPoint_WithValidInput_ShouldCreatePickupPoint() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        CreatePickupPointInput input = new CreatePickupPointInput(
                accountId,
                "home",
                new Location(24.9, 9.2, 0.5)
        );

        // Act
        createPickupPointUseCase.execute(input);

        // Assert
        assertFalse(mockPickupPointRepository.byAccountId(accountId).isEmpty());
    }

    @Test
    void testCreatePickupPoint_AlreadyExists() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        CreatePickupPointInput input = new CreatePickupPointInput(
                accountId,
                "home",
                new Location(24.9, 9.2, 0.5)
        );

        // Act
        createPickupPointUseCase.execute(input);

        // Assert
        assertFalse(mockPickupPointRepository.byAccountId(accountId).isEmpty());
        assertThrows(IllegalStateException.class, () -> createPickupPointUseCase.execute(input));
    }

    @Test
    void testCreatePickupPoint_emptyName() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        CreatePickupPointInput input = new CreatePickupPointInput(
                accountId,
                "",
                new Location(24.9, 9.2, 0.5)
        );

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> createPickupPointUseCase.execute(input));
    }

    @Test
    void testCreatePickupPoint_WithInvalidInput_ShouldThrowException() {
        // Arrange
        UUID pickupPointId = UUID.randomUUID();
        CreatePickupPointInput input = new CreatePickupPointInput(
                pickupPointId,
                null,
                new Location(24.9, 9.2, 0.5)
        );

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> createPickupPointUseCase.execute(input));
    }

    @Test
    void testCreateScheduleItem_WithValidInput_ShouldCreateScheduleItem() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        Account account = Account.create(accountId, "Niels Jr.");
        mockAccountRepository.save(account);

        CreateScheduleItemInput input = new CreateScheduleItemInput(
                accountId,
                TrashType.BULK,
                ScheduleFrequency.WEEKLY,
                new ScheduleDate(
                        DayOfTheWeek.MONDAY,
                        3616130253L
                )
        );

        // Act
        createScheduleItemUseCase.execute(input);

        // Assert
        assertFalse(mockScheduleItemRepository.byAccountId(accountId).isEmpty());
    }

    @Test
    void testCreateScheduleItem_WithInvalidInput_ShouldThrowException() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        Account account = Account.create(accountId, "Niels");
        mockAccountRepository.save(account);

        CreateScheduleItemInput input = new CreateScheduleItemInput(
                null,
                TrashType.BULK,
                ScheduleFrequency.WEEKLY,
                new ScheduleDate(
                        DayOfTheWeek.MONDAY,
                        3616130253L
                )
        );

        // Act & Assert
        assertThrows(NoSuchElementException.class, () -> createScheduleItemUseCase.execute(input));
    }

    @Test
    void testUpdateScheduleItemById_WithValidInput_ShouldUpdateScheduleItem() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        Account account = Account.create(accountId, "Niels Middle");
        mockAccountRepository.save(account);

        CreateScheduleItemInput input = new CreateScheduleItemInput(
                accountId,
                TrashType.BULK,
                ScheduleFrequency.WEEKLY,
                new ScheduleDate(
                        DayOfTheWeek.MONDAY,
                        3616130253L
                )
        );
        createScheduleItemUseCase.execute(input);
        UUID scheduleItemId = mockScheduleItemRepository.byAccountId(accountId).get(0).getScheduleId();
        UpdateScheduleItemByIdInput updateInput = new UpdateScheduleItemByIdInput(
                accountId,
                scheduleItemId,
                true
        );

        // Act
        updateScheduleItemByIdUseCase.execute(updateInput);

        // Assert
        ScheduleItem updatedScheduleItem = mockScheduleItemRepository.byId(scheduleItemId).orElse(null);
        assertNotNull(updatedScheduleItem);
        assertEquals(TrashType.BULK, updatedScheduleItem.getTrashType());
        assertEquals(ScheduleFrequency.WEEKLY, updatedScheduleItem.getFrequency());
        assertEquals(DayOfTheWeek.MONDAY, updatedScheduleItem.getScheduleDate().scheduleDay());
        assertTrue(updatedScheduleItem.isDisabled());
    }

    @Test
    void testUpdateScheduleItemById_WithInvalidInput_ShouldThrowException() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        Account account = Account.create(accountId, "Niels Sr.");
        mockAccountRepository.save(account);

        CreateScheduleItemInput input = new CreateScheduleItemInput(
                accountId,
                TrashType.BULK,
                ScheduleFrequency.WEEKLY,
                new ScheduleDate(
                        DayOfTheWeek.MONDAY,
                        3616130253L
                )
        );
        createScheduleItemUseCase.execute(input);
        UUID scheduleItemId = mockScheduleItemRepository.byAccountId(accountId).get(0).getScheduleId();
        UpdateScheduleItemByIdInput updateInput = new UpdateScheduleItemByIdInput(
                null,
                scheduleItemId,
                true
        );

        // Act & Assert
        assertThrows(NoSuchElementException.class, () -> updateScheduleItemByIdUseCase.execute(updateInput));
    }

    @Test
    void testScheduleItemById_WithValidInput_UpdateScheduleItemById() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        UUID scheduleId = UUID.randomUUID();
        boolean disabled = false;
        Account account = Account.create(accountId, "Jurre");
        ScheduleItem item = ScheduleItem.create(scheduleId, accountId, TrashType.BULK, ScheduleFrequency.WEEKLY, new ScheduleDate(DayOfTheWeek.MONDAY, new Date().getTime()), new Date(), disabled);

        mockAccountRepository.save(account);
        mockScheduleItemRepository.save(item);

        UpdateScheduleItemByIdInput input = new UpdateScheduleItemByIdInput(accountId, scheduleId, !disabled);

        // Act
        assertFalse(mockScheduleItemRepository.byId(scheduleId).orElseThrow().isDisabled());
        updateScheduleItemByIdUseCase.execute(input);

        // Assert
        assertTrue(mockScheduleItemRepository.saveWasCalled(item, 1));
        assertTrue(mockScheduleItemRepository.byId(scheduleId).orElseThrow().isDisabled());
    }

    @Test
    void testScheduleItemById_WithNoValidInput_UpdateScheduleItemById() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        UUID badAccountId = UUID.randomUUID();
        UUID scheduleId = UUID.randomUUID();
        boolean disabled = false;
        Account account = Account.create(accountId, "Jurre");
        Account badAccount = Account.create(badAccountId, "Bad actor");
        ScheduleItem item = ScheduleItem.create(scheduleId, accountId, TrashType.BULK, ScheduleFrequency.WEEKLY, new ScheduleDate(DayOfTheWeek.MONDAY, new Date().getTime()), new Date(), disabled);

        mockAccountRepository.save(account);
        mockAccountRepository.save(badAccount);
        mockScheduleItemRepository.save(item);

        UpdateScheduleItemByIdInput input = new UpdateScheduleItemByIdInput(accountId, scheduleId, !disabled);
        UpdateScheduleItemByIdInput badInput = new UpdateScheduleItemByIdInput(UUID.randomUUID(), scheduleId, !disabled);
        UpdateScheduleItemByIdInput badInput2 = new UpdateScheduleItemByIdInput(UUID.randomUUID(), scheduleId, !disabled);
        UpdateScheduleItemByIdInput badInput3 = new UpdateScheduleItemByIdInput(badAccountId, scheduleId, !disabled);

        // Act
        assertFalse(mockScheduleItemRepository.byId(scheduleId).orElseThrow().isDisabled());
        updateScheduleItemByIdUseCase.execute(input);

        // Assert
        assertThrows(NoSuchElementException.class, () -> updateScheduleItemByIdUseCase.execute(badInput));
        assertThrows(NoSuchElementException.class, () -> updateScheduleItemByIdUseCase.execute(badInput2));
        assertThrows(IllegalArgumentException.class, () -> updateScheduleItemByIdUseCase.execute(badInput3));
    }

    @Test
    void testScheduleItemsByAccountId_WithValidAccountId_ReturnsCorrectScheduleItems() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        Account account = Account.create(accountId, "Jurre");
        ScheduleItem item1 = ScheduleItem.create(UUID.randomUUID(), accountId, TrashType.BULK, ScheduleFrequency.WEEKLY, new ScheduleDate(DayOfTheWeek.MONDAY, new Date().getTime()), new Date(), false);
        ScheduleItem item2 = ScheduleItem.create(UUID.randomUUID(), accountId, TrashType.HAZARDOUS, ScheduleFrequency.MONTHLY, new ScheduleDate(DayOfTheWeek.FRIDAY, new Date().getTime()), new Date(), true);

        mockAccountRepository.save(account);
        mockScheduleItemRepository.save(item1);
        mockScheduleItemRepository.save(item2);

        ScheduleItemsByAccountIdInput input = new ScheduleItemsByAccountIdInput(accountId);

        // Act
        scheduleItemsByAccountIdUseCase.execute(input);

        // Assert
        scheduleItemsByAccountIdOutputPort.assertPresented();
        assertEquals(2, mockScheduleItemRepository.byAccountId(accountId).size());
    }

    @Test
    void testScheduleItemsByAccountId_WithValidAccountId_ReturnsZeroScheduleItems() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        Account account = Account.create(accountId, "Jurre");
        mockAccountRepository.save(account);
        ScheduleItemsByAccountIdInput input = new ScheduleItemsByAccountIdInput(accountId);

        // Act
        scheduleItemsByAccountIdUseCase.execute(input);

        // Assert
        scheduleItemsByAccountIdOutputPort.assertPresented();
        assertEquals(0, mockScheduleItemRepository.byAccountId(accountId).size());
    }

    @Test
    void testScheduleItemsByAccountId_WithInvalidAccountId_ReturnsCorrectScheduleItems() {
        UUID realAccountId = UUID.randomUUID();
        Account realAccount = Account.create(realAccountId, "Real ofc");
        UUID fakeAccountId = UUID.randomUUID();
        ScheduleItem item = ScheduleItem.create(UUID.randomUUID(), realAccountId, TrashType.BULK, ScheduleFrequency.WEEKLY, new ScheduleDate(DayOfTheWeek.MONDAY, new Date().getTime()), new Date(), false);
        ScheduleItemsByAccountIdInput input = new ScheduleItemsByAccountIdInput(fakeAccountId);

        mockAccountRepository.save(realAccount);
        mockScheduleItemRepository.save(item);

        // Act
        scheduleItemsByAccountIdUseCase.execute(new ScheduleItemsByAccountIdInput(realAccountId));

        // Assert
        scheduleItemsByAccountIdOutputPort.assertPresented();
        assertEquals(1, mockScheduleItemRepository.byAccountId(realAccountId).size());
        assertThrows(NoSuchElementException.class, () -> scheduleItemsByAccountIdUseCase.execute(input));
    }

    @Test
    void testCreateScheduleItem_WithValidInput_CreateScheduleItem() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        UUID scheduleId = UUID.randomUUID();
        Account account = Account.create(accountId, "Jurre");

        mockAccountRepository.save(account);

        CreateScheduleItemInput input = new CreateScheduleItemInput(scheduleId, accountId, TrashType.BULK, ScheduleFrequency.WEEKLY, new ScheduleDate(DayOfTheWeek.MONDAY, new Date().getTime()), new Date(), false);
        // Act
        assertFalse(mockScheduleItemRepository.byId(scheduleId).isPresent());
        createScheduleItemUseCase.execute(input);

        // Assert
        assertTrue(mockScheduleItemRepository.byId(scheduleId).isPresent());
    }

    @Test
    void testCreateScheduleItem_WithValidInputNoScheduleId_CreateScheduleItem() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        Account account = Account.create(accountId, "Jurre");

        mockAccountRepository.save(account);

        CreateScheduleItemInput input = new CreateScheduleItemInput(accountId, TrashType.BULK, ScheduleFrequency.WEEKLY, new ScheduleDate(DayOfTheWeek.MONDAY, new Date().getTime()));
        // Act
        createScheduleItemUseCase.execute(input);

        // Assert
        assertEquals(1, mockScheduleItemRepository.byAccountId(accountId).size());
    }

    @Test
    void testCreateScheduleItem_WithoutValidInput_CreateScheduleItem() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        UUID badAccountId = UUID.randomUUID();
        UUID scheduleId = UUID.randomUUID();
        Account account = Account.create(accountId, "Jurre");

        mockAccountRepository.save(account);

        CreateScheduleItemInput input = new CreateScheduleItemInput(scheduleId, accountId, TrashType.BULK, ScheduleFrequency.WEEKLY, new ScheduleDate(DayOfTheWeek.MONDAY, new Date().getTime()), new Date(), false);
        CreateScheduleItemInput badInput = new CreateScheduleItemInput(scheduleId, badAccountId, TrashType.BULK, ScheduleFrequency.WEEKLY, new ScheduleDate(DayOfTheWeek.MONDAY, new Date().getTime()), new Date(), false);
        // Act
        assertFalse(mockScheduleItemRepository.byId(scheduleId).isPresent());
        createScheduleItemUseCase.execute(input);

        // Assert
        assertThrows(NoSuchElementException.class, () -> createScheduleItemUseCase.execute(badInput));
        assertThrows(IllegalStateException.class, () -> createScheduleItemUseCase.execute(input));
    }
}
