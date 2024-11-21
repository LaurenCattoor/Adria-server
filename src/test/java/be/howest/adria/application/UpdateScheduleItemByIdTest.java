package be.howest.adria.application;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.pickupdrones.UpdateScheduleItemById;
import be.howest.adria.application.pickupdrones.UpdateScheduleItemByIdInput;
import be.howest.adria.application.shared.MockAccountRepository;
import be.howest.adria.application.shared.MockScheduleItemRepository;
import be.howest.adria.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.NoSuchElementException;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class UpdateScheduleItemByIdTest {
    private MockScheduleItemRepository mockScheduleItemRepository;
    private MockAccountRepository mockAccountRepository;
    private UseCase<UpdateScheduleItemByIdInput> useCase;

    @BeforeEach
    void setUp() {
        mockScheduleItemRepository = new MockScheduleItemRepository();
        mockAccountRepository = new MockAccountRepository();
        useCase = new UpdateScheduleItemById(mockScheduleItemRepository, mockAccountRepository);
    }

    @Test
    void testExecute_WithValidInput_UpdateScheduleItemById() {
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
        useCase.execute(input);

        // Assert
        assertTrue(mockScheduleItemRepository.saveWasCalled(item, 1));
        assertTrue(mockScheduleItemRepository.byId(scheduleId).orElseThrow().isDisabled());
    }

    @Test
    void testExecute_WithNoValidInput_UpdateScheduleItemById() {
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
        useCase.execute(input);

        // Assert
        assertThrows(NoSuchElementException.class, () -> useCase.execute(badInput));
        assertThrows(NoSuchElementException.class, () -> useCase.execute(badInput2));
        assertThrows(IllegalArgumentException.class, () -> useCase.execute(badInput3));
    }
}
