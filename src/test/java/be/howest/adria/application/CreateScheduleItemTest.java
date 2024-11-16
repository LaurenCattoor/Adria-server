package be.howest.adria.application;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.pickupdrones.CreateScheduleItem;
import be.howest.adria.application.pickupdrones.CreateScheduleItemInput;
import be.howest.adria.application.shared.MockAccountRepository;
import be.howest.adria.application.shared.MockScheduleItemRepository;
import be.howest.adria.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.NoSuchElementException;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CreateScheduleItemTest {
    private MockScheduleItemRepository mockScheduleItemRepository;
    private MockAccountRepository mockAccountRepository;
    private UseCase<CreateScheduleItemInput> useCase;

    @BeforeEach
    void setUp() {
        mockScheduleItemRepository = new MockScheduleItemRepository();
        mockAccountRepository = new MockAccountRepository();
        useCase = new CreateScheduleItem(mockScheduleItemRepository, mockAccountRepository);
    }

    @Test
    void testExecute_WithValidInput_CreateScheduleItem() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        UUID scheduleId = UUID.randomUUID();
        Account account = Account.create(accountId, "Jurre");

        mockAccountRepository.save(account);

        CreateScheduleItemInput input = new CreateScheduleItemInput(scheduleId, accountId, TrashType.BULK, ScheduleFrequency.WEEKLY, new ScheduleDate(DayOfTheWeek.MONDAY, new Date().getTime()), new Date(), false);
        // Act
        assertFalse(mockScheduleItemRepository.byId(scheduleId).isPresent());
        useCase.execute(input);

        // Assert
        assertTrue(mockScheduleItemRepository.byId(scheduleId).isPresent());
    }

    @Test
    void testExecute_WithValidInputNoScheduleId_CreateScheduleItem() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        Account account = Account.create(accountId, "Jurre");

        mockAccountRepository.save(account);

        CreateScheduleItemInput input = new CreateScheduleItemInput(accountId, TrashType.BULK, ScheduleFrequency.WEEKLY, new ScheduleDate(DayOfTheWeek.MONDAY, new Date().getTime()));
        // Act
        useCase.execute(input);

        // Assert
        assertEquals(1, mockScheduleItemRepository.byAccountId(accountId).size());
    }

    @Test
    void testExecute_WithoutValidInput_CreateScheduleItem() {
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
        useCase.execute(input);

        // Assert
        assertThrows(NoSuchElementException.class, () -> useCase.execute(badInput));
        assertThrows(IllegalStateException.class, () -> useCase.execute(input));
    }
}
