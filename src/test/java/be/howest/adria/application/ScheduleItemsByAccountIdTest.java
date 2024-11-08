package be.howest.adria.application;

import be.howest.adria.application.contracts.usecases.UseCase;
import be.howest.adria.application.pickupdrones.ScheduleItemsByAccountId;
import be.howest.adria.application.pickupdrones.ScheduleItemsByAccountIdInput;
import be.howest.adria.application.shared.MockAccountRepository;
import be.howest.adria.application.shared.MockScheduleItemRepository;
import be.howest.adria.application.shared.MockScheduleItemsByAccountIdOutput;
import be.howest.adria.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.NoSuchElementException;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ScheduleItemsByAccountIdTest {
    private MockScheduleItemRepository mockScheduleItemRepository;
    private MockAccountRepository mockAccountRepository;
    private MockScheduleItemsByAccountIdOutput mockOutputPort;
    private UseCase<ScheduleItemsByAccountIdInput> useCase;

    @BeforeEach
    void setUp(){
        mockScheduleItemRepository = new MockScheduleItemRepository();
        mockAccountRepository = new MockAccountRepository();
        mockOutputPort = new MockScheduleItemsByAccountIdOutput();
        useCase = new ScheduleItemsByAccountId(mockScheduleItemRepository, mockAccountRepository, mockOutputPort);
    }

    @Test
    void testExecute_WithValidAccountId_ReturnsCorrectScheduleItems() {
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
        useCase.execute(input);

        // Assert
        mockOutputPort.assertPresented();
        assertEquals(2, mockScheduleItemRepository.byAccountId(accountId).size());
    }

    @Test
    void testExecute_WithValidAccountId_ReturnsZerpScheduleItems() {
        // Arrange
        UUID accountId = UUID.randomUUID();
        Account account = Account.create(accountId, "Jurre");
        mockAccountRepository.save(account);
        ScheduleItemsByAccountIdInput input = new ScheduleItemsByAccountIdInput(accountId);
        // Act
        useCase.execute(input);

        // Assert
        mockOutputPort.assertPresented();
        assertEquals(0, mockScheduleItemRepository.byAccountId(accountId).size());
    }

    @Test
    void testExecute_WithInvalidAccountId_ReturnsCorrectScheduleItems() {
        UUID realAccountId = UUID.randomUUID();
        Account realAccount = Account.create(realAccountId, "Real ofc");
        UUID fakeAccountId = UUID.randomUUID();
        ScheduleItem item = ScheduleItem.create(UUID.randomUUID(), realAccountId, TrashType.BULK, ScheduleFrequency.WEEKLY, new ScheduleDate(DayOfTheWeek.MONDAY, new Date().getTime()), new Date(), false);
        ScheduleItemsByAccountIdInput input = new ScheduleItemsByAccountIdInput(fakeAccountId);

        mockAccountRepository.save(realAccount);
        mockScheduleItemRepository.save(item);

        // Act
        useCase.execute(new ScheduleItemsByAccountIdInput(realAccountId));

        // Assert
        mockOutputPort.assertPresented();
        assertEquals(1, mockScheduleItemRepository.byAccountId(realAccountId).size());
        assertThrows(NoSuchElementException.class, () -> useCase.execute(input));
    }


}
