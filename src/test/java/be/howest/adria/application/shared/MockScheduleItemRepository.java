package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.repositories.ScheduleItemRepository;
import be.howest.adria.domain.ScheduleItem;

import java.util.*;

public class MockScheduleItemRepository implements ScheduleItemRepository {
    private final List<ScheduleItem> scheduleItems = new ArrayList<>();

    @Override
    public Optional<ScheduleItem> byId(UUID id) {
        return scheduleItems.stream()
                .filter(item -> item.getScheduleId().equals(id))
                .findFirst();
    }

    @Override
    public List<ScheduleItem> byAccountId(UUID accountId) {
        return scheduleItems.stream()
                .filter(item -> item.getAccountId().equals(accountId))
                .toList();
    }

    @Override
    public void save(ScheduleItem scheduleItem) {
        scheduleItems.add(scheduleItem);
    }

    @Override
    public void remove(ScheduleItem scheduleItem) {
        scheduleItems.remove(scheduleItem);
    }

    public void clear() {
        scheduleItems.clear();
    }

    public boolean saveWasCalled(ScheduleItem scheduleItem, int times) {
        return scheduleItems.stream()
                .filter(item -> item.getScheduleId().equals(scheduleItem.getScheduleId()))
                .count() == (times + 1); // +1 as it starts with a save
    }
}
