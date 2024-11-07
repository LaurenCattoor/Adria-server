package be.howest.adria.application.contracts.repositories;

import be.howest.adria.domain.ScheduleItem;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ScheduleItemRepository {
    Optional<ScheduleItem> byId(UUID id);

    List<ScheduleItem> byUserId(UUID userId);

    void save(ScheduleItem scheduleItem);

    void remove(ScheduleItem scheduleItem);
}
